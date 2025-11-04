// Represents the user registration payload submitted from the client.
package org.example.frontend.requests;

import lombok.Data;

@Data
// Data transfer object for signup requests.
public class RegisterRequest {
    private String companyName;
    private String industry;
    private Integer companySizeChoice;
    private String phone;
    private String website;
    private String email;
    private String password;
    private String role;
    private String department;
    private String avatarUrl;
    private Boolean isVerified = false;
}
