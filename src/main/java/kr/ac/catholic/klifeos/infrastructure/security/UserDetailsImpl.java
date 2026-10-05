package kr.ac.catholic.klifeos.infrastructure.security;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.UserJpaEntity;
import lombok.Getter;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@NullMarked
public class UserDetailsImpl implements UserDetails {
    @Getter
    private final Long id;
    private final String username;
    private final String password;
    private final boolean enabled;
    private final boolean blocked;
    private final String authorities;

    public UserDetailsImpl(UserJpaEntity user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.password = user.getPassword();
        this.enabled = user.getEnabled();
        this.blocked = user.getIsBlocked();
        this.authorities = "ROLE_" + user.getRole().name();
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public boolean isAccountNonLocked() {
        return !blocked;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singleton(new SimpleGrantedAuthority(authorities));
    }

}
