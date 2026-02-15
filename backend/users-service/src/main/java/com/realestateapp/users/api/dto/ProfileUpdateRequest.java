package com.realestateapp.users.api.dto;

import jakarta.validation.constraints.Size;
import java.util.List;

public class ProfileUpdateRequest {

    @Size(max = 200)
    private String fullName;

    @Size(max = 120)
    private String city;

    private List<String> languages;

    /** JSON string stored as jsonb. Example: {"budget":"50L"} */
    private String preferencesJson;

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }

    public String getPreferencesJson() {
        return preferencesJson;
    }

    public void setPreferencesJson(String preferencesJson) {
        this.preferencesJson = preferencesJson;
    }
}
