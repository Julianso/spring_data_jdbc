package org.itk.spring_jdbc.model;

import lombok.AllArgsConstructor;
import org.itk.spring_jdbc.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@AllArgsConstructor
public class UserDetailsModel implements UserDetails {

    private final User user;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(this.user.getRole().name()));
    }

    @Override
    public String getPassword() { return this.user.getPassword(); }

    @Override
    public String getUsername() { return this.user.getEmail(); }

    @Override
    public boolean isAccountNonLocked() {
        return user.isAccountNonLocked();
    }
}
