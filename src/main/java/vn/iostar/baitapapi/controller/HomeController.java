package vn.iostar.baitapapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import vn.iostar.baitapapi.bean.Company;
import vn.iostar.baitapapi.service.CategoryService;
import vn.iostar.baitapapi.service.ProductServices;

import java.util.HashMap;
import java.util.Map;

/**
 * HomeController - Demo @Autowired và @Qualifier
 * 
 * @Autowired: Tự động tiêm phụ thuộc (Dependency Injection)
 * @Qualifier: Chỉ định Bean cụ thể khi có nhiều Bean cùng kiểu
 * Demo 3 cách injection: Constructor, Field, Setter
 */
@Controller
@RequestMapping("/home")
public class HomeController {
    
    // CÁCH 1: Field Injection với @Autowired
    // Inject Bean Company từ XML configuration
    @Autowired
    @Qualifier("companyXml")
    private Company company;
    
    // CÁCH 2: Constructor Injection (Recommended)
    // Inject CategoryService và ProductServices
    private final CategoryService categoryService;
    private final ProductServices productServices;
    
    @Autowired
    public HomeController(CategoryService categoryService, ProductServices productServices) {
        this.categoryService = categoryService;
        this.productServices = productServices;
    }
    
    // CÁCH 3: Setter Injection
    private CategoryService defaultCategoryService;
    
    @Autowired
    public void setDefaultCategoryService(CategoryService defaultCategoryService) {
        this.defaultCategoryService = defaultCategoryService;
    }
    
    /**
     * Demo cả 3 cách injection
     */
    @GetMapping("/demo")
    @ResponseBody
    public Map<String, Object> demoInjection() {
        Map<String, Object> response = new HashMap<>();
        
        // Field Injection - Company từ XML
        Map<String, String> companyInfo = new HashMap<>();
        companyInfo.put("name", company.getName());
        companyInfo.put("slogan", company.getSlogan());
        companyInfo.put("method", "Field Injection with @Autowired and @Qualifier");
        response.put("company", companyInfo);
        
        // Constructor Injection - Services
        Map<String, Object> servicesInfo = new HashMap<>();
        servicesInfo.put("categoryCount", categoryService.findAll().size());
        servicesInfo.put("productCount", productServices.findAll().size());
        servicesInfo.put("method", "Constructor Injection (Recommended)");
        response.put("services", servicesInfo);
        
        // Setter Injection
        Map<String, Object> setterInfo = new HashMap<>();
        setterInfo.put("categoryService", defaultCategoryService != null ? "Injected" : "null");
        setterInfo.put("method", "Setter Injection");
        response.put("setterInjection", setterInfo);
        
        return response;
    }
}
