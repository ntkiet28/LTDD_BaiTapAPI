package vn.iostar.baitapapi.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * CÁCH 1: Bean được khai báo thủ công trong file XML
 * Class này không có annotation, sẽ được cấu hình trong applicationContext.xml
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Company {
    private String name;
    private String slogan;
    private String logo;
    
    public void displayInfo() {
        System.out.println("=== Company Information ===");
        System.out.println("Name: " + name);
        System.out.println("Slogan: " + slogan);
        System.out.println("Logo: " + logo);
        System.out.println("===========================");
    }
}
