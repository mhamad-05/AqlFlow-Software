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
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    // 📝 Register
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email is already in use!");
        }

        // Create new user
        User user = new User();
        user.setCompanyName(request.getCompanyName());
        user.setIndustry(request.getIndustry());
        user.setTeamSize(request.getTeamSize());
        user.setPhone(request.getPhone());
        user.setWebsite(request.getWebsite());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setAgreedTerms(request.getAgreedTerms());
        user.setIsActive(true);

        User savedUser = userRepository.save(user);

        // Generate JWT token
        String token = jwtUtil.generateToken(savedUser.getEmail());

        return new AuthResponse(
                token,
                savedUser.getId(),
                savedUser.getCompanyName(),
                savedUser.getIndustry(),
                savedUser.getTeamSize().name(),
                savedUser.getPhone(),
                savedUser.getWebsite(),
                savedUser.getEmail(),
                savedUser.getRole().name()
        );
    }

    // 🔐 Login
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
                user.getTeamSize().name(),
                user.getPhone(),
                user.getWebsite(),
                user.getEmail(),
                user.getRole().name()
        );
    }

    // ✅ Token validation (optional for middleware)
    public boolean validateToken(String token) {
        return jwtUtil.validateToken(token);
    }
}
