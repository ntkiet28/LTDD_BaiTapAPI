package vn.iostar.baitapapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Properties;

/**
 * Configuration class cho Upload File, Email và REST API
 */
@Configuration
@EnableWebMvc
public class AppConfig implements WebMvcConfigurer {
    
    /**
     * Bean StandardServletMultipartResolver để hỗ trợ upload file
     * Spring Boot 3.x sử dụng StandardServletMultipartResolver thay vì CommonsMultipartResolver
     * 
     * Cấu hình trong application.properties:
     * - spring.servlet.multipart.max-file-size=10MB
     * - spring.servlet.multipart.max-request-size=10MB
     */
    @Bean(name = "multipartResolver")
    public StandardServletMultipartResolver multipartResolver() {
        StandardServletMultipartResolver resolver = new StandardServletMultipartResolver();
        System.out.println("✅ StandardServletMultipartResolver Bean đã được cấu hình");
        return resolver;
    }
    
    /**
     * Cấu hình static resources
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/static/**")
                .addResourceLocations("classpath:/static/");
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/");
    }
    
    /**
     * Bean JavaMailSender để gửi email
     * 
     * Cấu hình cho Gmail:
     * - Host: smtp.gmail.com
     * - Port: 587 (TLS) hoặc 465 (SSL)
     * - Username: your-email@gmail.com
     * - Password: App Password (không phải mật khẩu Gmail thông thường)
     * 
     * Cách bật App Password cho Gmail:
     * 1. Vào Google Account -> Security
     * 2. Bật 2-Step Verification
     * 3. Tạo App Password: Security -> 2-Step Verification -> App passwords
     * 4. Chọn "Mail" và device, copy mật khẩu 16 ký tự
     */
    @Bean
    public JavaMailSender javaMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        
        // Cấu hình SMTP server (Gmail)
        mailSender.setHost("smtp.gmail.com");
        mailSender.setPort(587);
        
        // Thông tin xác thực - NÊN lấy từ application.properties
        mailSender.setUsername("${spring.mail.username}");
        mailSender.setPassword("${spring.mail.password}");
        
        // Cấu hình properties
        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.starttls.required", "true");
        props.put("mail.debug", "false"); // Bật true để debug
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
        
        System.out.println("✅ JavaMailSender Bean đã được cấu hình");
        System.out.println("⚠️  Nhớ cấu hình email credentials trong application.properties!");
        
        return mailSender;
    }
}
