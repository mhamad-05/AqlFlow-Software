// Tracks tokens that should no longer be accepted by the API.
package com.aqlura.companymanager.aqlflow.auth;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
// Maintains an in-memory blacklist keyed by token value.
public class TokenBlacklistService {

    private final Map<String, Long> blacklistedTokens = new ConcurrentHashMap<>();

    // Stores a token alongside its expiration timestamp.
    public void blacklistToken(String token, long expiresAtMillis) {
        if (token == null || token.isBlank()) {
            return;
        }
        blacklistedTokens.put(token, expiresAtMillis);
    }

    // Determines whether the token is present and still considered invalid.
    public boolean isTokenBlacklisted(String token) {
        if (token == null) {
            return false;
        }

        Long expiry = blacklistedTokens.get(token);
        if (expiry == null) {
            return false;
        }

        if (expiry < System.currentTimeMillis()) {
            blacklistedTokens.remove(token);
            return false;
        }

        return true;
    }
}
