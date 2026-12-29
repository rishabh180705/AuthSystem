package com.AuthSystem.secureStream.security;

import com.AuthSystem.secureStream.entity.Subscriptions;
import com.AuthSystem.secureStream.entity.User;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.stream.Collectors;


@Getter
public class UserPrincipal implements UserDetails {

    private final String email;
    private final String password;
    private final boolean enabled;
    private final boolean accountNonLocked;
    private final Subscriptions subscriptionStatus;
    private final Integer tokenVersion;
    private final Collection<? extends GrantedAuthority> authorities;

    public UserPrincipal(User user) {
       // this.id = user.getId();
        this.email = user.getEmail();
        this.password = user.getPassword();
        this.enabled = user.isEnabled();
        this.accountNonLocked = user.isAccountNonLocked();
        this.subscriptionStatus = user.getSubscriptionStatus();
        this.tokenVersion = user.getTokenVersion();
        this.authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.name()))
                .collect(Collectors.toList());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return accountNonLocked;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }
}