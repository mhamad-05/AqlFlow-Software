// Defines structure for API error responses sent to clients.
package com.aqlura.companymanager.aqlflow.core.exception;

import lombok.Builder;
import lombok.Value;

import java.time.Instant;
import java.util.List;

@Value
@Builder
// Represents the payload returned when a request fails validation or processing.
public class ApiError {
    Instant timestamp;
    int status;
    String error;
    String message;
    String path;
    @Builder.Default
    // Captures individual validation or processing issues.
    List<String> details = List.of();
}
