// Holds credentials submitted during login.
package com.aqlura.companymanager.aqlflow.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
// Captures the username and password for authentication.
public class LoginRequest {
    @NotBlank(message = "Username is required")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;
}
