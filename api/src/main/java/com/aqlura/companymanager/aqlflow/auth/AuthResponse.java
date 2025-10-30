package com.aqlura.companymanager.aqlflow.auth;

import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private String type = "Bearer";
    private Long id;

    private String companyName;
    private String industry;
    private String teamSize;
    private String phone;
    private String website;
    private String email;
    private String role;

    public AuthResponse(String token, Long id, String companyName, String industry,
                        String teamSize, String phone, String website, String email, String role) {
        this.token = token;
        this.id = id;
        this.companyName = companyName;
        this.industry = industry;
        this.teamSize = teamSize;
        this.phone = phone;
        this.website = website;
        this.email = email;
        this.role = role;
    }
}
