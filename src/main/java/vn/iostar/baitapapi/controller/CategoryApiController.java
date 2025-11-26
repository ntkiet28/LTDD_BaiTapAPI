package vn.iostar.baitapapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.iostar.baitapapi.entity.Category;
import vn.iostar.baitapapi.entity.Product;
import vn.iostar.baitapapi.service.CategoryService;
import vn.iostar.baitapapi.service.ProductServices;

import java.util.List;

/**
 * RESTful API Controller cho Category
 * Base path: /api/v1/category
 */
@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryApiController {
    
    private final CategoryService categoryService;
    private final ProductServices productServices;
    
    /**
     * GET /api/v1/category
     * Hiển thị tất cả các danh mục
     */
    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {
        List<Category> categories = categoryService.findAll();
        return ResponseEntity.ok(categories);
    }
    
    /**
     * GET /api/v1/category/{categoryId}/products
     * Hiển thị tất cả sản phẩm theo từng danh mục
     */
    @GetMapping("/{categoryId}/products")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable Long categoryId) {
        List<Product> products = productServices.findByCategory(categoryId);
        return ResponseEntity.ok(products);
    }
}
