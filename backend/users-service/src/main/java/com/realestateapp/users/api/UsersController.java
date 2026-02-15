package com.realestateapp.users.api;

import com.realestateapp.users.api.dto.MeResponse;
import com.realestateapp.users.api.dto.ProfileUpdateRequest;
import com.realestateapp.users.domain.ProfileEntity;
import com.realestateapp.users.domain.UserEntity;
import com.realestateapp.users.repo.UserRepository;
import com.realestateapp.users.service.UserProvisioningService;
import jakarta.validation.Valid;
import java.time.OffsetDateTime;
import java.util.StringJoiner;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UsersController {

    private final UserProvisioningService provisioningService;
    private final UserRepository userRepository;

    public UsersController(
            UserProvisioningService provisioningService, UserRepository userRepository) {
        this.provisioningService = provisioningService;
        this.userRepository = userRepository;
    }

    @GetMapping("/me")
    public MeResponse me(Authentication authentication) {
        UserEntity u = provisioningService.getOrCreateFromAuth(authentication);
        return toMeResponse(u);
    }

    @PutMapping("/me/profile")
    public MeResponse updateProfile(
            @Valid @RequestBody ProfileUpdateRequest req, Authentication authentication) {
        UserEntity u = provisioningService.getOrCreateFromAuth(authentication);

        ProfileEntity p = u.getProfile();
        if (p == null) {
            p = new ProfileEntity();
            p.setUser(u);
            u.setProfile(p);
        }

        if (req.getFullName() != null) p.setFullName(req.getFullName());
        if (req.getCity() != null) p.setCity(req.getCity());
        if (req.getLanguages() != null) {
            StringJoiner sj = new StringJoiner(",");
            for (String lang : req.getLanguages()) {
                if (lang != null && !lang.isBlank()) sj.add(lang.trim());
            }
            p.setLanguagesCsv(sj.toString());
        }
        if (req.getPreferencesJson() != null) p.setPreferencesJson(req.getPreferencesJson());

        p.setUpdatedAt(OffsetDateTime.now());
        u.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(u);

        return toMeResponse(u);
    }

    private MeResponse toMeResponse(UserEntity u) {
        MeResponse r = new MeResponse();
        r.setId(u.getId());
        r.setUsername(u.getUsername());
        r.setPrimaryRole(u.getPrimaryRole());
        if (u.getProfile() != null) {
            MeResponse.Profile p = new MeResponse.Profile();
            p.fullName = u.getProfile().getFullName();
            p.city = u.getProfile().getCity();
            p.languagesCsv = u.getProfile().getLanguagesCsv();
            p.preferencesJson = u.getProfile().getPreferencesJson();
            r.setProfile(p);
        }
        return r;
    }
}
