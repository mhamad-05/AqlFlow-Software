// Coordinates registration, login, and token lifecycle operations.
package com.aqlura.companymanager.aqlflow.auth;

import com.aqlura.companymanager.aqlflow.user.User;
import com.aqlura.companymanager.aqlflow.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
// Encapsulates the authentication business logic.
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenBlacklistService tokenBlacklistService;

    // Registers a new account and returns its authentication context.
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email is already in use!");
        }
        User user = User.builder()
                .companyName(request.getCompanyName())
                .industry(request.getIndustry())
                .companySizeChoice(request.getCompanySizeChoice())
                .phone(request.getPhone())
                .website(request.getWebsite())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .department(request.getDepartment())
                .avatarUrl(request.getAvatarUrl())
                .isVerified(request.getIsVerified() != null ? request.getIsVerified() : false)
                .build();

        User savedUser = userRepository.save(user);

        // Generate JWT token
        String token = jwtUtil.generateToken(savedUser.getEmail());

        // Return complete response
        return new AuthResponse(
                token,
                savedUser.getId(),
                savedUser.getCompanyName(),
                savedUser.getIndustry(),
                savedUser.getCompanySizeChoice(),
                savedUser.getPhone(),
                savedUser.getWebsite(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }

    // Authenticates a user and issues a new JWT.
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtUtil.generateToken(userDetails.getUsername());

        return new AuthResponse(
                token,
                user.getId(),
                user.getCompanyName(),
                user.getIndustry(),
                user.getCompanySizeChoice(),
                user.getPhone(),
                user.getWebsite(),
                user.getEmail(),
                user.getRole()
        );
    }

    // Validates an incoming token to confirm it was issued by the system.
    public boolean validateToken(String token) {
        return jwtUtil.validateToken(token);
    }

    // Adds the supplied token to the blacklist until it expires.
    public void logout(String token) {
        if (token == null || token.isBlank()) {
            return;
        }

        long expiry;
        try {
            expiry = jwtUtil.extractExpiration(token).getTime();
        } catch (Exception ex) {
            expiry = System.currentTimeMillis();
        }

        tokenBlacklistService.blacklistToken(token, expiry);
    }
}
