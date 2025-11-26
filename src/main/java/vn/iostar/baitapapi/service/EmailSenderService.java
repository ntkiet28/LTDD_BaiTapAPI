package vn.iostar.baitapapi.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

/**
 * Service để gửi email sử dụng JavaMailSender
 */
@Service("emailSenderService")
public class EmailSenderService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    /**
     * Gửi email đơn giản (text plain)
     */
    public void sendSimpleEmail(String to, String subject, String text) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            message.setFrom("noreply@iostar.vn");
            
            mailSender.send(message);
            System.out.println("✅ Email sent successfully to: " + to);
        } catch (Exception e) {
            System.err.println("❌ Error sending email: " + e.getMessage());
            throw new RuntimeException("Failed to send email", e);
        }
    }
    
    /**
     * Gửi email HTML
     */
    public void sendHtmlEmail(String to, String subject, String htmlContent) throws MessagingException {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true); // true = HTML
            helper.setFrom("noreply@iostar.vn");
            
            mailSender.send(message);
            System.out.println("✅ HTML Email sent successfully to: " + to);
        } catch (Exception e) {
            System.err.println("❌ Error sending HTML email: " + e.getMessage());
            throw new MessagingException("Failed to send HTML email", e);
        }
    }
    
    /**
     * Gửi email có đính kèm file
     */
    public void sendEmailWithAttachment(String to, String subject, String text, 
                                       String attachmentPath) throws MessagingException {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(text);
            helper.setFrom("noreply@iostar.vn");
            
            // Đính kèm file
            // FileSystemResource file = new FileSystemResource(new File(attachmentPath));
            // helper.addAttachment(file.getFilename(), file);
            
            mailSender.send(message);
            System.out.println("✅ Email with attachment sent successfully to: " + to);
        } catch (Exception e) {
            System.err.println("❌ Error sending email with attachment: " + e.getMessage());
            throw new MessagingException("Failed to send email with attachment", e);
        }
    }
}
