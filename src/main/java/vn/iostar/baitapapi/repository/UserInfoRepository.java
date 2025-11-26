package vn.iostar.baitapapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.iostar.baitapapi.entity.UserInfo;

import java.util.Optional;

/**
 * Repository cho UserInfo - Spring Security
 */
@Repository
public interface UserInfoRepository extends JpaRepository<UserInfo, Long> {
    
    Optional<UserInfo> findByUsername(String username);
    
    Optional<UserInfo> findByEmail(String email);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
}
