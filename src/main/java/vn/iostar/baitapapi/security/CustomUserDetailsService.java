package vn.iostar.baitapapi.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import vn.iostar.baitapapi.entity.UserInfo;
import vn.iostar.baitapapi.repository.UserInfoRepository;

/**
 * CustomUserDetailsService - Implementation của UserDetailsService
 * Chịu trách nhiệm load thông tin user từ Database cho Spring Security
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    
    private final UserInfoRepository userInfoRepository;
    
    /**
     * Load user by username từ database
     * Method này được Spring Security tự động gọi khi authenticate
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserInfo userInfo = userInfoRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "User not found with username: " + username));
        
        // Wrap UserInfo entity vào UserInfoDetails (implements UserDetails)
        return new UserInfoDetails(userInfo);
    }
}
