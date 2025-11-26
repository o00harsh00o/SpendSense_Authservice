package com.spendsense.authservice.config;

import org.springframework.stereotype.Component;

/**
 * Dummy JwtUtil - replace with real implementation as needed.
 */
@Component
public class JwtUtil {

    // TODO: implement token creation and validation
    public String generateToken(String subject) {
        return "token-" + subject;
    }

    public boolean validateToken(String token) {
        return token != null && token.startsWith("token-");
    }
}
