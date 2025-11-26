package vn.iostar.baitapapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO cho request đăng ký
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SignupRequest {
    private String username;
    private String password;
    private String email;
    private String fullName;
    private String phone;
    private String roles; // "ROLE_USER" hoặc "ROLE_USER,ROLE_ADMIN"
}
