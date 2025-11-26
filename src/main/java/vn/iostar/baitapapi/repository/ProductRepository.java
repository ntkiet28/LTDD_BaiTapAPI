package vn.iostar.baitapapi.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.iostar.baitapapi.entity.Product;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository cho Product - sử dụng JPA Repository
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Tìm product theo tên (partial match)
    List<Product> findByNameContainingIgnoreCase(String name);
    
    // Tìm product theo category
    List<Product> findByCategoryId(Long categoryId);
    
    // Tìm product theo khoảng giá
    List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    
    // Tìm product còn hàng
    List<Product> findByStockGreaterThan(Integer stock);
    
    // Tìm product với pagination
    Page<Product> findAll(Pageable pageable);
    
    // Custom query với @Query
    @Query("SELECT p FROM Product p WHERE p.category.id = :categoryId AND p.price <= :maxPrice")
    List<Product> findByCategoryAndMaxPrice(@Param("categoryId") Long categoryId, 
                                           @Param("maxPrice") BigDecimal maxPrice);
    
    // Tìm 10 sản phẩm bán chạy nhất (theo soldQuantity)
    @Query("SELECT p FROM Product p ORDER BY p.soldQuantity DESC")
    List<Product> findTopSellingProducts(Pageable pageable);
    
    // Tìm sản phẩm mới nhất (tạo trong 7 ngày gần đây)
    @Query("SELECT p FROM Product p WHERE p.createdAt >= :sevenDaysAgo ORDER BY p.createdAt DESC")
    List<Product> findNewestProducts(@Param("sevenDaysAgo") LocalDateTime sevenDaysAgo, Pageable pageable);
}
