package com.cardealership.security;

import lombok.RequiredArgsConstructor;
import com.cardealership.persistence.entity.UserEntity;
import com.cardealership.persistence.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CurrentUserService {

    private final UserRepository userRepository;

    public UUID getCurrentKeycloakId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !(authentication.getPrincipal() instanceof Jwt jwt)) {
            throw new IllegalStateException("User is not authenticated");
        }

        return UUID.fromString(jwt.getSubject());
    }

    public String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !(authentication.getPrincipal() instanceof Jwt jwt)) {
            throw new IllegalStateException("User is not authenticated");
        }

        return jwt.getClaimAsString("preferred_username");
    }

    public boolean hasRole(String role) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null) {
            return false;
        }

        String authorityName = "ROLE_" + role;

        return authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(authorityName::equals);
    }

    public boolean isAdmin() {
        return hasRole("ADMIN");
    }

    public boolean isManager() {
        return hasRole("MANAGER");
    }

    public boolean isWarehouseAdmin() {
        return hasRole("WAREHOUSE_ADMIN");
    }

    public boolean isUser() {
        return hasRole("USER");
    }

    public UserEntity getCurrentUser() {
        UUID keycloakId = getCurrentKeycloakId();

        return userRepository.findByKeycloakId(keycloakId)
                .orElseThrow(() -> new IllegalStateException("Current user is not linked with database user"));
    }
}