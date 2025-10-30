package org.example.frontend.model;

import java.time.LocalDateTime;

public class UserModel {
    private String userId;
    private String companyName;
    private int companySizeChoice;
    private String industry;
    private String email;
    private String password;
    private String website;
    private String role; // e.g., "admin", "manager", "employee"
    private String department;
    private String phone;
    private String avatarUrl;
    private boolean isVerified;
    private LocalDateTime joinedAt;
    private LocalDateTime lastLoginAt;

    public UserModel() {}

    public UserModel(String userId, String companyName, String email, String password, String role) {
        this.userId = userId;
        this.companyName = companyName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.joinedAt = LocalDateTime.now();
        this.isVerified = false;
    }

    // ---------- GETTERS ----------
    public String getUserId() { return userId; }
    public String getCompanyName() { return companyName; }
    public int getCompanySizeChoice() { return companySizeChoice; }
    public String getIndustry() { return industry; }
    public String getEmail() { return email; }
    public String getPasswordField() { return password; }
    public String getWebsite() { return website; }
    public String getRole() { return role; }
    public String getDepartment() { return department; }
    public String getPhone() { return phone; }
    public String getAvatarUrl() { return avatarUrl; }
    public boolean isVerified() { return isVerified; }
    public LocalDateTime getJoinedAt() { return joinedAt; }
    public LocalDateTime getLastLoginAt() { return lastLoginAt; }

    // ---------- SETTERS ----------
    public void setUserId(String userId) { this.userId = userId; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public void setCompanySizeChoice(int companySizeChoice) {this.companySizeChoice = companySizeChoice;}
    public void setIndustry(String industry) { this.industry = industry; }
    public void setEmail(String email) {this.email = email; }
    public void setWebsite(String website) { this.website = website; }
    public void setPasswordField(String passwordField) { this.password = passwordField; }
    public void setRole(String role) { this.role = role; }
    public void setDepartment(String department) { this.department = department; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
    public void setVerified(boolean verified) { isVerified = verified; }
    public void setJoinedAt(LocalDateTime joinedAt) { this.joinedAt = joinedAt; }
    public void setLastLoginAt(LocalDateTime lastLoginAt) { this.lastLoginAt = lastLoginAt; }

    // ---------- UTILITIES ----------
    @Override
    public String toString() {
        return companyName + " (" + role + ")";
    }
}
