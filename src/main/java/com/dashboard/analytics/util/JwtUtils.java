package com.dashboard.analytics.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

/**
 * Utility class for JWT operations
 */
@Component
public class JwtUtils {

    /**
     * Extract the user email from the JWT token
     * 
     * @param authentication the current authentication
     * @return the user email or null if not available
     */
    public String extractEmail(Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof Jwt) {
            Jwt jwt = (Jwt) authentication.getPrincipal();
            return jwt.getClaim("email");
        }
        return null;
    }
    
    /**
     * Extract the user ID (subject) from the JWT token
     * 
     * @param authentication the current authentication
     * @return the user ID or null if not available
     */
    public String extractUserId(Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof Jwt) {
            Jwt jwt = (Jwt) authentication.getPrincipal();
            return jwt.getSubject();
        }
        return null;
    }
}