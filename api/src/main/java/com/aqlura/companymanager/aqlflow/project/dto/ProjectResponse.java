package com.aqlura.companymanager.aqlflow.project.dto;

import com.aqlura.companymanager.aqlflow.project.ProjectStatus;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Value
@Builder
public class ProjectResponse {
    Long id;
    String projectCode;
    String name;
    String owner;
    String category;
    ProjectStatus status;
    LocalDate startDate;
    LocalDate dueDate;
    String headline;
    String description;
    Integer progress;
    Integer priority;
    String client;
    BigDecimal budget;
    String heroImage;
    String icon;
    String accentColor;
    List<String> tags;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}
