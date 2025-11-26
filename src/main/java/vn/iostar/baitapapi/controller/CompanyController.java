package vn.iostar.baitapapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.iostar.baitapapi.bean.Company;

import java.util.HashMap;
import java.util.Map;

/**
 * CompanyController - Demo Bean từ XML Configuration
 * @RestController kết hợp @Controller và @ResponseBody
 */
@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyController {
    
    // Inject Bean được khai báo trong XML (applicationContext.xml)
    private final @Qualifier("companyXml") Company companyXml;
    
    @GetMapping("/info")
    public Map<String, String> getCompanyInfo() {
        Map<String, String> response = new HashMap<>();
        response.put("source", "XML Configuration (applicationContext.xml)");
        response.put("name", companyXml.getName());
        response.put("slogan", companyXml.getSlogan());
        response.put("logo", companyXml.getLogo());
        return response;
    }
}
