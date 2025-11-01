package com.aqlura.companymanager.aqlflow.project.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ProjectSummaryResponse {
    long total;
    long active;
    long completed;
    long upcoming;
}
