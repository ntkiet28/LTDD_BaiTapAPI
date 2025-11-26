package vn.iostar.baitapapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportResource;

/**
 * Main application class - khởi tạo Spring IoC Container
 * @SpringBootApplication bao gồm:
 *   - @Configuration: Đánh dấu class này là nguồn cấu hình Bean
 *   - @EnableAutoConfiguration: Tự động cấu hình Spring dựa trên dependencies
 *   - @ComponentScan: Quét và đăng ký các Bean trong package
 */
@SpringBootApplication
@ImportResource("classpath:applicationContext.xml") // Import cấu hình XML cho Bean
public class BaiTapApiApplication {

    public static void main(String[] args) {
        // Khởi động Spring IoC Container
        SpringApplication.run(BaiTapApiApplication.class, args);
        System.out.println("Spring IoC Container đã được khởi động thành công!");
    }
}
