package com.aqlura.companymanager.aqlflow.core.exception;

import lombok.Builder;
import lombok.Value;

import java.time.Instant;
import java.util.List;

@Value
@Builder
public class ApiError {
    Instant timestamp;
    int status;
    String error;
    String message;
    String path;
    @Builder.Default
    List<String> details = List.of();
}
