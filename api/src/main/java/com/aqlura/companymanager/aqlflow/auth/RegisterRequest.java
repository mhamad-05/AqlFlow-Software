// Collects fields required to create a new user account.
package com.aqlura.companymanager.aqlflow.auth;

import lombok.Data;

@Data
// Represents the incoming registration form payload.
public class RegisterRequest {
    private String companyName;
    private String industry;
    private Integer companySizeChoice;
    private String phone;
    private String website;
    private String email;
    private String password;
    private String role;
    private String department;
    private String avatarUrl;
    private Boolean isVerified = false;
}
