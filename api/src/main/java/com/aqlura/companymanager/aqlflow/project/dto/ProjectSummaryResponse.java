// Represents dashboard counts derived from project data.
package com.aqlura.companymanager.aqlflow.project.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
// Carries aggregate project metrics back to the client.
public class ProjectSummaryResponse {
    long total;
    long active;
    long completed;
    long upcoming;
}
