package com.aqlura.companymanager.aqlflow.user;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔑 Unique User ID (optional for external references)
    @Column(name = "user_id", unique = true, length = 100)
    private String userId;

    // 🏢 Company Information
    @NotBlank(message = "Company name is required")
    @Size(min = 2, max = 100, message = "Company name must be between 2 and 100 characters")
    @Column(name = "company_name", nullable = false)
    private String companyName;

    @Column(name = "industry", length = 100)
    private String industry;

    // 👥 Company Size (stored as INT in DB)
    @Column(name = "company_size_choice")
    private Integer companySizeChoice;

    // ☎️ Contact & Web Info
    @Column(length = 30)
    private String phone;

    @Column(length = 150)
    private String website;

    // 📧 Authentication
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    @Column(unique = true, nullable = false, length = 100)
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    @Column(nullable = false, length = 255)
    private String password;

    // 🧑‍💼 Role & Department
    @NotNull(message = "Role is required")
    @Column(name = "role", length = 50, nullable = false)
    private String role;

    @Column(name = "department", length = 100)
    private String department;

    // 🖼️ Profile
    @Column(name = "avatar_url", columnDefinition = "TEXT")
    private String avatarUrl;

    // ✅ Status
    @Column(name = "is_verified", nullable = false)
    private Boolean isVerified = false;

    // 🕒 Timestamps
    @Column(name = "joined_at", updatable = false)
    private LocalDateTime joinedAt = LocalDateTime.now();

    @Column(name = "last_login_at")
    private LocalDateTime lastLoginAt;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
