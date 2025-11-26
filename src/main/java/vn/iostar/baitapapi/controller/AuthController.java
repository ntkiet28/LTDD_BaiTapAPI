package vn.iostar.baitapapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import vn.iostar.baitapapi.dto.AuthResponse;
import vn.iostar.baitapapi.dto.SigninRequest;
import vn.iostar.baitapapi.dto.SignupRequest;
import vn.iostar.baitapapi.entity.UserInfo;
import vn.iostar.baitapapi.repository.UserInfoRepository;
import vn.iostar.baitapapi.security.UserInfoDetails;

/**
 * AuthController - Xử lý API đăng ký và đăng nhập
 * 
 * Endpoints:
 * - POST /api/auth/signup - Đăng ký user mới
 * - POST /api/auth/signin - Đăng nhập
 * - GET /api/auth/profile - Lấy thông tin user hiện tại
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final UserInfoRepository userInfoRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    
    /**
     * POST /api/auth/signup - Đăng ký user mới
     * 
     * Quy trình:
     * 1. Kiểm tra username/email đã tồn tại chưa
     * 2. Mã hóa password bằng BCryptPasswordEncoder
     * 3. Lưu user vào database
     * 4. Trả về response thành công
     */
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest request) {
        try {
            // Validate: kiểm tra username đã tồn tại
            if (userInfoRepository.existsByUsername(request.getUsername())) {
                return ResponseEntity
                        .badRequest()
                        .body(AuthResponse.builder()
                                .success(false)
                                .message("Username already exists!")
                                .build());
            }
            
            // Validate: kiểm tra email đã tồn tại
            if (userInfoRepository.existsByEmail(request.getEmail())) {
                return ResponseEntity
                        .badRequest()
                        .body(AuthResponse.builder()
                                .success(false)
                                .message("Email already exists!")
                                .build());
            }
            
            // Tạo UserInfo entity
            UserInfo userInfo = new UserInfo();
            userInfo.setUsername(request.getUsername());
            
            // Mã hóa password bằng BCryptPasswordEncoder
            userInfo.setPassword(passwordEncoder.encode(request.getPassword()));
            
            userInfo.setEmail(request.getEmail());
            userInfo.setFullName(request.getFullName());
            userInfo.setPhone(request.getPhone());
            
            // Set roles (mặc định là ROLE_USER nếu không có)
            String roles = (request.getRoles() != null && !request.getRoles().isEmpty()) 
                    ? request.getRoles() 
                    : "ROLE_USER";
            userInfo.setRoles(roles);
            
            userInfo.setEnabled(true);
            userInfo.setAccountNonExpired(true);
            userInfo.setAccountNonLocked(true);
            userInfo.setCredentialsNonExpired(true);
            
            // Lưu vào database
            UserInfo savedUser = userInfoRepository.save(userInfo);
            
            System.out.println("✅ User registered successfully: " + savedUser.getUsername());
            
            // Trả về response
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(AuthResponse.builder()
                            .success(true)
                            .message("User registered successfully!")
                            .username(savedUser.getUsername())
                            .email(savedUser.getEmail())
                            .roles(savedUser.getRoles())
                            .build());
            
        } catch (Exception e) {
            System.err.println("❌ Error during signup: " + e.getMessage());
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(AuthResponse.builder()
                            .success(false)
                            .message("Error: " + e.getMessage())
                            .build());
        }
    }
    
    /**
     * POST /api/auth/signin - Đăng nhập
     * 
     * Quy trình:
     * 1. Sử dụng AuthenticationManager để xác thực username/password
     * 2. Nếu thành công, lưu Authentication vào SecurityContext
     * 3. Trả về thông tin user
     */
    @PostMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody SigninRequest request) {
        try {
            // Tạo authentication token với username và password
            UsernamePasswordAuthenticationToken authToken = 
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(), 
                            request.getPassword()
                    );
            
            // AuthenticationManager sẽ:
            // 1. Gọi UserDetailsService.loadUserByUsername()
            // 2. So sánh password bằng PasswordEncoder.matches()
            // 3. Trả về Authentication nếu thành công, hoặc throw exception nếu thất bại
            Authentication authentication = authenticationManager.authenticate(authToken);
            
            // Lưu authentication vào SecurityContext (user đã được xác thực)
            SecurityContextHolder.getContext().setAuthentication(authentication);
            
            // Lấy thông tin user từ Authentication
            UserInfoDetails userDetails = (UserInfoDetails) authentication.getPrincipal();
            
            System.out.println("✅ User logged in successfully: " + userDetails.getUsername());
            
            // Trả về response
            return ResponseEntity.ok(AuthResponse.builder()
                    .success(true)
                    .message("Login successful!")
                    .username(userDetails.getUsername())
                    .email(userDetails.getEmail())
                    .roles(userInfoRepository.findByUsername(userDetails.getUsername())
                            .map(UserInfo::getRoles)
                            .orElse(""))
                    .build());
            
        } catch (BadCredentialsException e) {
            System.err.println("❌ Invalid credentials for user: " + request.getUsername());
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(AuthResponse.builder()
                            .success(false)
                            .message("Invalid username or password!")
                            .build());
                            
        } catch (Exception e) {
            System.err.println("❌ Error during signin: " + e.getMessage());
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(AuthResponse.builder()
                            .success(false)
                            .message("Error: " + e.getMessage())
                            .build());
        }
    }
    
    /**
     * GET /api/auth/profile - Lấy thông tin user hiện tại
     * Yêu cầu user đã đăng nhập (authenticated)
     */
    @GetMapping("/profile")
    public ResponseEntity<?> getProfile() {
        try {
            // Lấy authentication từ SecurityContext
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            
            if (authentication == null || !authentication.isAuthenticated()) {
                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body(AuthResponse.builder()
                                .success(false)
                                .message("Not authenticated!")
                                .build());
            }
            
            // Lấy username từ principal
            String username = authentication.getName();
            
            // Tìm user trong database
            UserInfo userInfo = userInfoRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            return ResponseEntity.ok(AuthResponse.builder()
                    .success(true)
                    .message("Profile retrieved successfully!")
                    .username(userInfo.getUsername())
                    .email(userInfo.getEmail())
                    .roles(userInfo.getRoles())
                    .build());
            
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(AuthResponse.builder()
                            .success(false)
                            .message("Error: " + e.getMessage())
                            .build());
        }
    }
    
    /**
     * POST /api/auth/logout - Đăng xuất
     */
    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok(AuthResponse.builder()
                .success(true)
                .message("Logout successful!")
                .build());
    }
}
