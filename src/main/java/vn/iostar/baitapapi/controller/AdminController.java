package vn.iostar.baitapapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.iostar.baitapapi.entity.Product;
import vn.iostar.baitapapi.entity.UserInfo;
import vn.iostar.baitapapi.service.ProductServices;
import vn.iostar.baitapapi.service.UserInfoService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * AdminController - Các API chỉ dành cho ADMIN
 * 
 * Demo @PreAuthorize để phân quyền trên method level
 */
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')") // Chỉ ADMIN mới truy cập được các endpoint trong controller này
public class AdminController {
    
    private final UserInfoService userInfoService;
    private final ProductServices productServices;
    
    /**
     * GET /api/admin/dashboard - Dashboard thống kê cho admin
     */
    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard() {
        Map<String, Object> dashboard = new HashMap<>();
        
        dashboard.put("totalUsers", userInfoService.findAll().size());
        dashboard.put("totalProducts", productServices.count());
        dashboard.put("message", "Welcome to Admin Dashboard");
        
        return ResponseEntity.ok(dashboard);
    }
    
    /**
     * GET /api/admin/users - Lấy danh sách tất cả users
     * Chỉ ADMIN mới có quyền xem danh sách user
     */
    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserInfo>> getAllUsers() {
        List<UserInfo> users = userInfoService.findAll();
        return ResponseEntity.ok(users);
    }
    
    /**
     * DELETE /api/admin/users/{id} - Xóa user
     * Chỉ ADMIN mới có quyền xóa user
     */
    @DeleteMapping("/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            userInfoService.delete(id);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "User deleted successfully");
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
            
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    /**
     * GET /api/admin/products - Lấy tất cả sản phẩm (cho admin)
     */
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productServices.findAll();
        return ResponseEntity.ok(products);
    }
    
    /**
     * PUT /api/admin/users/{id}/roles - Cập nhật roles của user
     * Chỉ ADMIN mới có quyền thay đổi roles
     */
    @PutMapping("/users/{id}/roles")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateUserRoles(@PathVariable Long id, 
                                             @RequestParam String roles) {
        try {
            UserInfo user = userInfoService.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            user.setRoles(roles);
            
            UserInfo updatedUser = userInfoService.update(id, user);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "User roles updated successfully");
            response.put("username", updatedUser.getUsername());
            response.put("roles", updatedUser.getRoles());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
            
            return ResponseEntity.badRequest().body(response);
        }
    }
}
