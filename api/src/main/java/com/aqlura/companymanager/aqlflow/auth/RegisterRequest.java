package com.aqlura.companymanager.aqlflow.auth;

import com.aqlura.companymanager.aqlflow.user.User;
import lombok.Data;

@Data
public class RegisterRequest {

    // 🏢 Company Information
    private String companyName;
    private String industry;
    private User.TeamSize teamSize;

    // ☎️ Contact & Web Info
    private String phone;
    private String website;

    // 📧 Authentication
    private String email;
    private String password;

    // 👤 Role & Status
    private User.Role role;
    private Boolean agreedTerms;
}
