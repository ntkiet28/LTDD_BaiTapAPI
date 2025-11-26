package vn.iostar.baitapapi.controller;

import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;
import vn.iostar.baitapapi.service.EmailSenderService;

import java.util.HashMap;
import java.util.Map;

/**
 * Controller để demo chức năng gửi Email
 * Sử dụng JavaMailSender đã được cấu hình trong AppConfig
 */
@RestController
@RequestMapping("/api/email")
public class EmailController {
    
    @Autowired
    @Qualifier("emailSenderService")
    private EmailSenderService emailSenderService;
    
    /**
     * Gửi email đơn giản
     */
    @PostMapping("/send")
    public Map<String, Object> sendEmail(
            @RequestParam String to,
            @RequestParam String subject,
            @RequestParam String message) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            emailSenderService.sendSimpleEmail(to, subject, message);
            response.put("success", true);
            response.put("message", "Email đã được gửi thành công");
            response.put("to", to);
            response.put("subject", subject);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Lỗi khi gửi email: " + e.getMessage());
            response.put("error", e.getClass().getSimpleName());
        }
        
        return response;
    }
    
    /**
     * Gửi email HTML
     */
    @PostMapping("/send-html")
    public Map<String, Object> sendHtmlEmail(
            @RequestParam String to,
            @RequestParam String subject,
            @RequestParam String htmlContent) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            emailSenderService.sendHtmlEmail(to, subject, htmlContent);
            response.put("success", true);
            response.put("message", "HTML Email đã được gửi thành công");
            response.put("to", to);
            response.put("subject", subject);
        } catch (MessagingException e) {
            response.put("success", false);
            response.put("message", "Lỗi khi gửi HTML email: " + e.getMessage());
            response.put("error", e.getClass().getSimpleName());
        }
        
        return response;
    }
    
    /**
     * Gửi email test
     */
    @GetMapping("/test")
    public Map<String, Object> testEmail(@RequestParam String to) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            String subject = "Test Email from Spring Boot";
            String message = "Đây là email test từ ứng dụng Spring Boot.\n\n"
                    + "Nếu bạn nhận được email này, nghĩa là JavaMailSender đã được cấu hình thành công!\n\n"
                    + "Best regards,\nIoStar Team";
            
            emailSenderService.sendSimpleEmail(to, subject, message);
            
            response.put("success", true);
            response.put("message", "Test email đã được gửi thành công");
            response.put("to", to);
            response.put("note", "Kiểm tra hộp thư đến (hoặc spam) của bạn");
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Lỗi khi gửi test email: " + e.getMessage());
            response.put("error", e.getClass().getSimpleName());
            response.put("note", "Đảm bảo đã cấu hình đúng email credentials trong application.properties");
        }
        
        return response;
    }
    
    /**
     * Hiển thị hướng dẫn cấu hình Gmail
     */
    @GetMapping("/setup-guide")
    public Map<String, Object> getSetupGuide() {
        Map<String, Object> response = new HashMap<>();
        
        response.put("title", "Hướng dẫn cấu hình Gmail để gửi email");
        response.put("steps", new String[]{
            "1. Truy cập: https://myaccount.google.com/security",
            "2. Bật '2-Step Verification' (Xác minh 2 bước)",
            "3. Sau khi bật, vào lại Security -> 2-Step Verification",
            "4. Kéo xuống cuối trang, chọn 'App passwords'",
            "5. Chọn app: 'Mail', device: 'Other' -> nhập tên (vd: Spring Boot)",
            "6. Copy mật khẩu 16 ký tự (dạng: xxxx xxxx xxxx xxxx)",
            "7. Mở file application.properties",
            "8. Cập nhật: spring.mail.username=your-email@gmail.com",
            "9. Cập nhật: spring.mail.password=xxxx-xxxx-xxxx-xxxx (app password)",
            "10. Restart application và test!"
        });
        
        response.put("configFile", "src/main/resources/application.properties");
        response.put("testEndpoint", "GET /api/email/test?to=recipient@example.com");
        
        return response;
    }
}
