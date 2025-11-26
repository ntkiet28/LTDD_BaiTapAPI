package vn.iostar.baitapapi.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import vn.iostar.baitapapi.entity.UserInfo;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * UserInfoDetails - Implementation của UserDetails cho Spring Security
 * Wrapper class chứa thông tin user từ database
 */
@RequiredArgsConstructor
public class UserInfoDetails implements UserDetails {
    
    private final UserInfo userInfo;
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Parse roles từ string "ROLE_USER,ROLE_ADMIN" thành List<GrantedAuthority>
        List<GrantedAuthority> authorities = Arrays.stream(userInfo.getRoles().split(","))
                .map(String::trim)
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
        
        return authorities;
    }
    
    @Override
    public String getPassword() {
        return userInfo.getPassword();
    }
    
    @Override
    public String getUsername() {
        return userInfo.getUsername();
    }
    
    @Override
    public boolean isAccountNonExpired() {
        return userInfo.getAccountNonExpired();
    }
    
    @Override
    public boolean isAccountNonLocked() {
        return userInfo.getAccountNonLocked();
    }
    
    @Override
    public boolean isCredentialsNonExpired() {
        return userInfo.getCredentialsNonExpired();
    }
    
    @Override
    public boolean isEnabled() {
        return userInfo.getEnabled();
    }
    
    // Helper methods
    public Long getId() {
        return userInfo.getId();
    }
    
    public String getEmail() {
        return userInfo.getEmail();
    }
    
    public String getFullName() {
        return userInfo.getFullName();
    }
}
