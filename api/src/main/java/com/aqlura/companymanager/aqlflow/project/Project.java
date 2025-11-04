// Maps the project aggregate to the database schema.
package com.aqlura.companymanager.aqlflow.project;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "projects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
// Represents a project tracked by the management platform.
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 50)
    @Column(name = "project_code", unique = true, nullable = false, length = 50)
    private String projectCode;

    @NotBlank
    @Size(max = 150)
    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @NotBlank
    @Size(max = 120)
    @Column(name = "owner", nullable = false, length = 120)
    private String owner;

    @Size(max = 80)
    @Column(name = "category", length = 80)
    private String category;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 32)
    private ProjectStatus status;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Size(max = 250)
    @Column(name = "headline", length = 250)
    private String headline;

    @Min(0)
    @Max(100)
    @Column(name = "progress_percent")
    private Integer progress;

    @Column(name = "priority_level")
    private Integer priority;

    @Column(name = "client", length = 120)
    private String client;

    @Column(name = "budget", precision = 12, scale = 2)
    private BigDecimal budget;

    @Column(name = "hero_image", length = 255)
    private String heroImage;

    @Column(name = "icon", length = 16)
    private String icon;

    @Column(name = "accent_color", length = 16)
    private String accentColor;

    @Builder.Default
    @ElementCollection
    @CollectionTable(name = "project_tags", joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "tag", length = 40)
    private List<String> tags = new ArrayList<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    // Initializes timestamps and default progress on insert.
    void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
        if (progress == null) {
            progress = 0;
        }
    }

    @PreUpdate
    // Refreshes the update timestamp on every modification.
    void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
