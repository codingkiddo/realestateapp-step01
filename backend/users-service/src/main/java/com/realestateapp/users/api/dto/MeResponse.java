package com.realestateapp.users.api.dto;

import java.util.UUID;

public class MeResponse {
    private UUID id;
    private String username;
    private String primaryRole;
    private Profile profile;

    public static class Profile {
        public String fullName;
        public String city;
        public String languagesCsv;
        public String preferencesJson;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPrimaryRole() {
        return primaryRole;
    }

    public void setPrimaryRole(String primaryRole) {
        this.primaryRole = primaryRole;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }
}
