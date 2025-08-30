package com.easyapps.easydues.security;

import io.jsonwebtoken.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * Utility class for handling JWT token creation and validation.
 */
@Component
public class JwtUtil {

    private final String secretKey;

    private final long expirationTime;

    /**
     * Constructor injects the secret key and expiration time from application properties.
     * 
     * @param secretKey the secret key used to sign JWT tokens
     * @param expirationTime the expiration time in milliseconds for the tokens
     */
    public JwtUtil(@Value("${app.jwt.secret}") String secretKey,
                   @Value("${app.jwt.expiration-in-ms}") long expirationTime) {
        this.secretKey = secretKey;
        this.expirationTime = expirationTime;
    }

    /**
     * Generates a JWT token with the user's email as subject.
     * Token is valid for the configured expiration time.
     * 
     * @param email user's email to be set as subject
     * @return the generated JWT token string
     */
    public String generateToken(String email) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expirationTime);

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(SignatureAlgorithm.HS256, secretKey)
                .compact();
    }

    /**
     * Extracts the email (subject) from the JWT token.
     * 
     * @param token the JWT token
     * @return the email stored as subject in the token
     */
    public String extractEmail(String token) {
        return Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    /**
     * Validates the token by checking if the email matches and the token is not expired.
     * 
     * @param token the JWT token
     * @param email the expected email to compare with token's subject
     * @return true if token is valid and not expired, false otherwise
     */
    public boolean validateToken(String token, String email) {
        final String tokenEmail = extractEmail(token);
        return (tokenEmail.equals(email) && !isTokenExpired(token));
    }

    /**
     * Checks if the token has expired.
     * 
     * @param token the JWT token
     * @return true if token is expired, false otherwise
     */
    private boolean isTokenExpired(String token) {
        Date expiration = Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return expiration.before(new Date());
    }
}
