package org.example.frontend.model;

import java.time.LocalDateTime;

public class UserModel {
    private String userId;
    private String fullName;
    private String email;
    private String password;
    private String role; // e.g., "admin", "manager", "employee"
    private String department;
    private String phone;
    private String avatarUrl;
    private boolean isVerified;
    private LocalDateTime joinedAt;
    private LocalDateTime lastLoginAt;

    public UserModel() {}

    public UserModel(String userId, String fullName, String email, String password, String role) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.joinedAt = LocalDateTime.now();
        this.isVerified = false;
    }

    // ---------- GETTERS ----------
    public String getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    public String getDepartment() { return department; }
    public String getPhone() { return phone; }
    public String getAvatarUrl() { return avatarUrl; }
    public boolean isVerified() { return isVerified; }
    public LocalDateTime getJoinedAt() { return joinedAt; }
    public LocalDateTime getLastLoginAt() { return lastLoginAt; }

    // ---------- SETTERS ----------
    public void setUserId(String userId) { this.userId = userId; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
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
        return fullName + " (" + role + ")";
    }
}
