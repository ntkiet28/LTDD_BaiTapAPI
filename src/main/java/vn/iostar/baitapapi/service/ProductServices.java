package vn.iostar.baitapapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.iostar.baitapapi.entity.Product;
import vn.iostar.baitapapi.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * ProductServices - Business logic cho Product
 * Thực hiện các thao tác: thêm/sửa/xóa/liệt kê sản phẩm
 */
@Service
@RequiredArgsConstructor
public class ProductServices {
    
    private final ProductRepository productRepository;
    
    /**
     * Liệt kê tất cả sản phẩm
     */
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    
    /**
     * Liệt kê sản phẩm với pagination
     */
    public Page<Product> findAll(Pageable pageable) {
        return productRepository.findAll(pageable);
    }
    
    /**
     * Tìm sản phẩm theo ID
     */
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }
    
    /**
     * Tìm sản phẩm theo tên
     */
    public List<Product> findByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }
    
    /**
     * Tìm sản phẩm theo category
     */
    public List<Product> findByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }
    
    /**
     * Tìm sản phẩm theo khoảng giá
     */
    public List<Product> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }
    
    /**
     * Thêm sản phẩm mới
     */
    @Transactional
    public Product create(Product product) {
        // Validate business rules
        if (product.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Price must be greater than 0");
        }
        if (product.getStock() < 0) {
            throw new RuntimeException("Stock cannot be negative");
        }
        
        return productRepository.save(product);
    }
    
    /**
     * Cập nhật sản phẩm
     */
    @Transactional
    public Product update(Long id, Product productDetails) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        
        // Cập nhật thông tin
        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setPrice(productDetails.getPrice());
        product.setStock(productDetails.getStock());
        product.setImageUrl(productDetails.getImageUrl());
        product.setCategory(productDetails.getCategory());
        
        return productRepository.save(product);
    }
    
    /**
     * Xóa sản phẩm
     */
    @Transactional
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }
    
    /**
     * Đếm tổng số sản phẩm
     */
    public long count() {
        return productRepository.count();
    }
    
    /**
     * Lấy sản phẩm còn hàng
     */
    public List<Product> findInStock() {
        return productRepository.findByStockGreaterThan(0);
    }
}
