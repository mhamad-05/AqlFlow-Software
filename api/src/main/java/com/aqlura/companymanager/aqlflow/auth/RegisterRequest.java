package com.aqlura.companymanager.aqlflow.auth;

import lombok.Data;

@Data
public class RegisterRequest {

    // 🏢 Company Information
    private String companyName;
    private String industry;
    private Integer companySizeChoice;  // matches `company_size_choice` INT in DB

    // ☎️ Contact & Web Info
    private String phone;
    private String website;

    // 📧 Authentication
    private String email;
    private String password;

    // 👤 Role & Department
    private String role;        // now plain String (not enum)
    private String department;  // new field in DB

    // 🖼️ Optional profile data
    private String avatarUrl;   // added to match DB column

    // ✅ Status
    private Boolean isVerified = false; // matches DB default
}
