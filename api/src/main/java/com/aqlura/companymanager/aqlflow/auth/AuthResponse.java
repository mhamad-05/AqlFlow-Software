// Represents the payload returned after successful authentication.
package com.aqlura.companymanager.aqlflow.auth;

import lombok.Data;

@Data
// Carries the token and user profile data for authenticated sessions.
public class AuthResponse {
    private String token;
    private String type = "Bearer";
    private Long id;
    private String companyName;
    private String industry;
    private Integer companySizeChoice;
    private String phone;
    private String website;
    private String email;
    private String role;
    // Builds the response using the key fields provided by AuthService.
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
