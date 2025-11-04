// Mirrors the authentication payload returned by the backend.
package org.example.frontend.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)
// Captures the session user information for the client.
public class UserModel {

    private String userId;
    private String companyName;
    private Integer companySizeChoice;
    private String industry;
    private String email;
    private String password;
    private String website;
    private String role;
    private String department;
    private String phone;
    private String avatarUrl;
    private boolean isVerified;
    private LocalDateTime joinedAt;
    private LocalDateTime lastLoginAt;

    private String token;
    private String type;

    public UserModel() {}

    public UserModel( String companyName, String email, String password, String role) {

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
    public Integer getCompanySizeChoice() { return companySizeChoice; }
    public String getIndustry() { return industry; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getWebsite() { return website; }
    public String getRole() { return role; }
    public String getDepartment() { return department; }
    public String getPhone() { return phone; }
    public String getAvatarUrl() { return avatarUrl; }
    public boolean isVerified() { return isVerified; }
    public LocalDateTime getJoinedAt() { return joinedAt; }
    public LocalDateTime getLastLoginAt() { return lastLoginAt; }
    public String getToken() { return token; }
    public String getType() { return type; }

    // ---------- SETTERS ----------
    public void setUserId(String userId) { this.userId = userId; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public void setCompanySizeChoice(Integer companySizeChoice) { this.companySizeChoice = companySizeChoice; }
    public void setIndustry(String industry) { this.industry = industry; }
    public void setEmail(String email) { this.email = email; }
    public void setWebsite(String website) { this.website = website; }
    public void setPassword(String passwordField) { this.password = passwordField; }
    public void setRole(String role) { this.role = role; }
    public void setDepartment(String department) { this.department = department; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
    public void setVerified(boolean verified) { isVerified = verified; }
    public void setJoinedAt(LocalDateTime joinedAt) { this.joinedAt = joinedAt; }
    public void setLastLoginAt(LocalDateTime lastLoginAt) { this.lastLoginAt = lastLoginAt; }
    public void setToken(String token) { this.token = token; }
    public void setType(String type) { this.type = type; }

    // ---------- UTILITIES ----------
    @Override
    public String toString() {
        return companyName + " (" + role + ")";
    }
}
