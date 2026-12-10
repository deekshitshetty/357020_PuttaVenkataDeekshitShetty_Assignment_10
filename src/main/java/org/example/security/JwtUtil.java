package org.example.security;

public class JwtUtil {

    public String generateToken(String username) {
        return "JWT_TOKEN_" + username;
    }

    public String extractUsername(String token) {
        return token.replace("JWT_TOKEN_", "");
    }
}