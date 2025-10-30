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

    // 🏢 Company Info
    @NotBlank(message = "Company name is required")
    @Size(min = 2, max = 100, message = "Company name must be between 2 and 100 characters")
    @Column(name = "company_name", nullable = false)
    private String companyName;

    @Column(name = "industry", length = 50)
    private String industry;

    @Enumerated(EnumType.STRING)
    @Column(name = "team_size", length = 20)
    private TeamSize teamSize = TeamSize.ONE_TO_TEN;

    public enum TeamSize {
        ONE_TO_TEN("1 - 10"),
        ELEVEN_TO_FIFTY("11 - 50"),
        FIFTY_ONE_TO_TWO_HUNDRED("51 - 200"),
        TWO_HUNDRED_ONE_TO_ONE_THOUSAND("201 - 1,000"),
        ONE_THOUSAND_PLUS("1,000+");

        private final String label;
        TeamSize(String label) { this.label = label; }
        public String getLabel() { return label; }
    }

    // ☎️ Contact & Web Info
    @Column(length = 30)
    private String phone;

    @Column(length = 100)
    private String website;

    // 📧 Authentication
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    @Column(nullable = false)
    private String password;

    // ✅ Misc
    @Column(name = "agreed_terms")
    private Boolean agreedTerms = false;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @NotNull(message = "Role is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private Role role = Role.HR;

    public enum Role {
        HR("HR"),
        FINANCE("Finance"),
        PROJECT_MANAGEMENT("Project Management");

        private final String label;
        Role(String label) { this.label = label; }
        public String getLabel() { return label; }
    }

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
