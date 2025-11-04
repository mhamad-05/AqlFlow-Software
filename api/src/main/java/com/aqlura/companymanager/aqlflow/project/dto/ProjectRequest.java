// Captures incoming project data from client requests.
package com.aqlura.companymanager.aqlflow.project.dto;

import com.aqlura.companymanager.aqlflow.project.ProjectStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
// Mutable payload used when creating or updating projects.
public class ProjectRequest {

    private Long id;

    @NotBlank(message = "Project code is required")
    @Size(max = 50, message = "Project code must be 50 characters or less")
    private String projectCode;

    @NotBlank(message = "Project name is required")
    @Size(max = 150, message = "Project name must be 150 characters or less")
    private String name;

    @NotBlank(message = "Owner is required")
    @Size(max = 120, message = "Owner must be 120 characters or less")
    private String owner;

    @Size(max = 80, message = "Category must be 80 characters or less")
    private String category;

    @NotNull(message = "Status is required")
    private ProjectStatus status;

    private LocalDate startDate;
    private LocalDate dueDate;

    @Size(max = 250, message = "Headline must be 250 characters or less")
    private String headline;

    private String description;

    @Min(value = 0, message = "Progress must be at least 0")
    @Max(value = 100, message = "Progress cannot exceed 100")
    private Integer progress;

    private Integer priority;
    private String client;
    private BigDecimal budget;
    private String heroImage;
    private String icon;
    private String accentColor;

    @Builder.Default
    private List<String> tags = new ArrayList<>();
}
