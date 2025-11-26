package vn.iostar.baitapapi.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

/**
 * SecurityConfig - Cấu hình Spring Security
 * 
 * @Configuration - Đánh dấu đây là class cấu hình
 * @EnableWebSecurity - Kích hoạt Spring Security
 * @EnableMethodSecurity - Cho phép sử dụng @PreAuthorize, @Secured trên methods
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
@RequiredArgsConstructor
public class SecurityConfig {
    
    private final UserDetailsService userDetailsService;
    
    /**
     * Bean PasswordEncoder - BCryptPasswordEncoder
     * Sử dụng thuật toán BCrypt để mã hóa mật khẩu
     * BCrypt là thuật toán one-way hashing mạnh mẽ, phù hợp cho password
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    /**
     * AuthenticationProvider - Cấu hình cách xác thực user
     * Sử dụng DaoAuthenticationProvider với:
     * - UserDetailsService: Load user từ database
     * - PasswordEncoder: So sánh password đã mã hóa
     */
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
    
    /**
     * AuthenticationManager - Quản lý quá trình authentication
     * Cần thiết cho việc authenticate trong controller (login API)
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) 
            throws Exception {
        return config.getAuthenticationManager();
    }
    
    /**
     * SecurityFilterChain - Cấu hình các rule bảo mật
     * 
     * Phân quyền URL:
     * - Public URLs (permitAll): /api/auth/**, /auth/**, /h2-console/**, /static/**
     * - User URLs: /products/**, /api/products/**
     * - Admin URLs: /admin/**, /api/admin/** (chỉ ADMIN mới truy cập được)
     * - Các URL khác: Yêu cầu authenticated
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Tắt CSRF cho REST API
            
            .authorizeHttpRequests(auth -> auth
                // Public endpoints - cho phép truy cập không cần đăng nhập
                .requestMatchers(
                    new AntPathRequestMatcher("/api/auth/**"),
                    new AntPathRequestMatcher("/home/**"),
                    new AntPathRequestMatcher("/api/company/**"),
                    new AntPathRequestMatcher("/auth/login"),
                    new AntPathRequestMatcher("/auth/register"),
                    new AntPathRequestMatcher("/h2-console/**"),
                    new AntPathRequestMatcher("/static/**"),
                    new AntPathRequestMatcher("/css/**"),
                    new AntPathRequestMatcher("/js/**"),
                    new AntPathRequestMatcher("/images/**")
                ).permitAll()
                
                // Admin endpoints - chỉ ADMIN mới truy cập được
                .requestMatchers(
                    new AntPathRequestMatcher("/admin/**"),
                    new AntPathRequestMatcher("/api/admin/**")
                ).hasRole("ADMIN")
                
                // User endpoints - yêu cầu role USER hoặc ADMIN
                .requestMatchers(
                    new AntPathRequestMatcher("/products/**"),
                    new AntPathRequestMatcher("/api/products/**")
                ).hasAnyRole("USER", "ADMIN")
                
                // API endpoints - yêu cầu authenticated
                .requestMatchers(new AntPathRequestMatcher("/api/**"))
                    .authenticated()
                
                // Tất cả request khác - yêu cầu authenticated
                .anyRequest().authenticated()
            )
            
            // Session stateless cho REST API
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            
            // Enable HTTP Basic Authentication cho REST API
            .httpBasic(basic -> {})
            
            // Disable form login (chỉ dùng REST API)
            .formLogin(form -> form.disable())
            .logout(logout -> logout.disable())
            
            // Cho phép iframe (cần cho H2 Console)
            .headers(headers -> headers
                .frameOptions(frame -> frame.sameOrigin())
            );
        
        return http.build();
    }
}
