package vn.iostar.baitapapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.iostar.baitapapi.entity.Category;

import java.util.Optional;

/**
 * Repository cho Category - sử dụng JPA Repository
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    // Spring Data JPA tự động implement các method cơ bản:
    // - save(), findById(), findAll(), deleteById(), count()...
    
    // Custom query methods
    Optional<Category> findByName(String name);
    
    boolean existsByName(String name);
}
