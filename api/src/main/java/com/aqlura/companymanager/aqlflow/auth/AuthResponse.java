package com.aqlura.companymanager.aqlflow.auth;

import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private String type = "Bearer";
    private Long id;

    // 🏢 Company Info
    private String companyName;
    private String industry;
    private Integer companySizeChoice; // replaces teamSize

    // ☎️ Contact & Web Info
    private String phone;
    private String website;

    // 📧 Authentication
    private String email;

    // 👤 Role
    private String role;

    // ✅ Constructor matching AuthService logic
    public AuthResponse(String token, Long id, String companyName, String industry,
                        Integer companySizeChoice, String phone, String website,
                        String email, String role) {
        this.token = token;
        this.id = id;
        this.companyName = companyName;
        this.industry = industry;
        this.companySizeChoice = companySizeChoice;
        this.phone = phone;
        this.website = website;
        this.email = email;
        this.role = role;
    }
}
