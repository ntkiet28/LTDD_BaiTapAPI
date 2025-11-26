package vn.iostar.baitapapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.iostar.baitapapi.entity.UserInfo;
import vn.iostar.baitapapi.repository.UserInfoRepository;

import java.util.List;
import java.util.Optional;

/**
 * UserInfoService - Service quản lý UserInfo với Spring Security
 * Sử dụng PasswordEncoder để mã hóa password
 */
@Service
@RequiredArgsConstructor
public class UserInfoService {
    
    private final UserInfoRepository userInfoRepository;
    private final PasswordEncoder passwordEncoder;
    
    /**
     * Tìm tất cả users
     */
    public List<UserInfo> findAll() {
        return userInfoRepository.findAll();
    }
    
    /**
     * Tìm user theo ID
     */
    public Optional<UserInfo> findById(Long id) {
        return userInfoRepository.findById(id);
    }
    
    /**
     * Tìm user theo username
     */
    public Optional<UserInfo> findByUsername(String username) {
        return userInfoRepository.findByUsername(username);
    }
    
    /**
     * Tìm user theo email
     */
    public Optional<UserInfo> findByEmail(String email) {
        return userInfoRepository.findByEmail(email);
    }
    
    /**
     * Đăng ký user mới với mã hóa password
     */
    @Transactional
    public UserInfo register(UserInfo userInfo) {
        // Validate
        if (userInfoRepository.existsByUsername(userInfo.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (userInfoRepository.existsByEmail(userInfo.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        
        // Mã hóa password bằng BCryptPasswordEncoder
        String encodedPassword = passwordEncoder.encode(userInfo.getPassword());
        userInfo.setPassword(encodedPassword);
        
        // Set default values
        if (userInfo.getRoles() == null || userInfo.getRoles().isEmpty()) {
            userInfo.setRoles("ROLE_USER");
        }
        if (userInfo.getEnabled() == null) {
            userInfo.setEnabled(true);
        }
        if (userInfo.getAccountNonExpired() == null) {
            userInfo.setAccountNonExpired(true);
        }
        if (userInfo.getAccountNonLocked() == null) {
            userInfo.setAccountNonLocked(true);
        }
        if (userInfo.getCredentialsNonExpired() == null) {
            userInfo.setCredentialsNonExpired(true);
        }
        
        return userInfoRepository.save(userInfo);
    }
    
    /**
     * Cập nhật user
     */
    @Transactional
    public UserInfo update(Long id, UserInfo userDetails) {
        UserInfo userInfo = userInfoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        
        userInfo.setEmail(userDetails.getEmail());
        userInfo.setFullName(userDetails.getFullName());
        userInfo.setPhone(userDetails.getPhone());
        userInfo.setRoles(userDetails.getRoles());
        userInfo.setEnabled(userDetails.getEnabled());
        
        // Nếu có password mới, mã hóa trước khi lưu
        if (userDetails.getPassword() != null && !userDetails.getPassword().isEmpty()) {
            userInfo.setPassword(passwordEncoder.encode(userDetails.getPassword()));
        }
        
        return userInfoRepository.save(userInfo);
    }
    
    /**
     * Đổi password
     */
    @Transactional
    public void changePassword(String username, String oldPassword, String newPassword) {
        UserInfo userInfo = userInfoRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Kiểm tra password cũ
        if (!passwordEncoder.matches(oldPassword, userInfo.getPassword())) {
            throw new RuntimeException("Old password is incorrect");
        }
        
        // Mã hóa và lưu password mới
        userInfo.setPassword(passwordEncoder.encode(newPassword));
        userInfoRepository.save(userInfo);
    }
    
    /**
     * Xóa user
     */
    @Transactional
    public void delete(Long id) {
        if (!userInfoRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userInfoRepository.deleteById(id);
    }
    
    /**
     * Kiểm tra username đã tồn tại
     */
    public boolean existsByUsername(String username) {
        return userInfoRepository.existsByUsername(username);
    }
    
    /**
     * Kiểm tra email đã tồn tại
     */
    public boolean existsByEmail(String email) {
        return userInfoRepository.existsByEmail(email);
    }
}
