package com.realestateapp.users.service;

import com.realestateapp.users.domain.ProfileEntity;
import com.realestateapp.users.domain.UserEntity;
import com.realestateapp.users.repo.UserRepository;
import jakarta.transaction.Transactional;
import java.time.OffsetDateTime;
import java.util.Set;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

@Service
public class UserProvisioningService {

    private final UserRepository userRepository;

    public UserProvisioningService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserEntity getOrCreateFromAuth(Authentication authentication) {
        if (!(authentication.getPrincipal() instanceof Jwt jwt)) {
            throw new IllegalStateException("Expected JWT principal");
        }

        final String sub = jwt.getSubject();

        final String preferred = jwt.getClaimAsString("preferred_username");
        final String normalizedUsername =
                (preferred == null || preferred.isBlank()) ? "user-" + sub : preferred;

        final String primaryRole = pickPrimaryRole(authentication);

        return userRepository
                .findByKeycloakSub(sub)
                .map(
                        u -> {
                            u.setUpdatedAt(OffsetDateTime.now());
                            if (u.getPrimaryRole() == null && primaryRole != null) u.setPrimaryRole(primaryRole);
                            if (u.getUsername() == null || u.getUsername().isBlank())
                                u.setUsername(normalizedUsername);
                            return u;
                        })
                .orElseGet(
                        () -> {
                            UserEntity u = new UserEntity();
                            u.setKeycloakSub(sub);
                            u.setUsername(normalizedUsername);
                            u.setPrimaryRole(primaryRole);

                            ProfileEntity p = new ProfileEntity();
                            p.setUser(u);
                            u.setProfile(p);

                            return userRepository.save(u);
                        });
    }

    private String pickPrimaryRole(Authentication authentication) {
        Set<String> known = Set.of("ROLE_OWNER", "ROLE_AGENT", "ROLE_BUYER", "ROLE_ADMIN");
        for (GrantedAuthority ga : authentication.getAuthorities()) {
            if (known.contains(ga.getAuthority())) return ga.getAuthority().replace("ROLE_", "");
        }
        return null;
    }
}
