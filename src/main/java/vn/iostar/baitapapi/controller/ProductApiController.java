package vn.iostar.baitapapi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.iostar.baitapapi.entity.Product;
import vn.iostar.baitapapi.repository.ProductRepository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * RESTful API Controller cho Product
 * Base path: /api/v1/products
 */
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductApiController {
    
    private final ProductRepository productRepository;
    
    /**
     * GET /api/v1/products/top-selling
     * Hiển thị 10 sản phẩm có số lượng bán nhiều nhất
     */
    @GetMapping("/top-selling")
    public ResponseEntity<List<Product>> getTopSellingProducts() {
        Pageable pageable = PageRequest.of(0, 10);
        List<Product> products = productRepository.findTopSellingProducts(pageable);
        return ResponseEntity.ok(products);
    }
    
    /**
     * GET /api/v1/products/newest
     * Hiển thị 10 sản phẩm được tạo trong vòng 7 ngày gần đây
     */
    @GetMapping("/newest")
    public ResponseEntity<List<Product>> getNewestProducts() {
        LocalDateTime sevenDaysAgo = LocalDateTime.now().minusDays(7);
        Pageable pageable = PageRequest.of(0, 10);
        List<Product> products = productRepository.findNewestProducts(sevenDaysAgo, pageable);
        return ResponseEntity.ok(products);
    }
}
