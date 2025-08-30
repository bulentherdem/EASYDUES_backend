package com.easyapps.easydues.security;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureException;

/**
 * Filter that checks JWT token in the Authorization header for each request.
 * If the token is valid and not expired, it sets the authenticated user in the SecurityContext.
 * Otherwise, it logs appropriate warnings and lets the request proceed without authentication.
 */
public class JwtAuthorizationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;

    /**
     * Constructor injecting JwtUtil and UserDetailsService to validate token and load user info.
     */
    public JwtAuthorizationFilter(JwtUtil jwtUtil, CustomUserDetailsService userDetailsService) {
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    /**
     * Extract JWT token from request, validate it, and set authentication if valid.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        try {
            String jwt = extractJwtFromRequest(request);

            if (StringUtils.hasText(jwt)) {
                // Extract user email (subject) from token
                String email = jwtUtil.extractEmail(jwt);

                // If email is present and no authentication is set yet in SecurityContext
                if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    // Load user details from database or other source
                    UserDetails userDetails = userDetailsService.loadUserByUsername(email);

                    // Validate the token using email and expiration
                    if (jwtUtil.validateToken(jwt, userDetails.getUsername())) {
                        // Create authentication token for Spring Security context
                        UsernamePasswordAuthenticationToken authentication =
                                new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                        // Attach request details to the authentication object
                        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                        // Set the authentication in the SecurityContext to mark the user as authenticated
                        SecurityContextHolder.getContext().setAuthentication(authentication);
                        logger.info("JWT valid, setting authentication for user: " + userDetails.getUsername());                        
                    }
                    else {
                    	logger.warn("JWT validation failed for user: " + userDetails.getUsername());
                    }
                }
            }
        } catch (ExpiredJwtException ex) {
            // Token has expired; log warning but continue filter chain (unauthenticated)
            logger.warn("JWT token expired: " + ex.getMessage());
        } catch (MalformedJwtException | SignatureException | IllegalArgumentException ex) {
            // Token is malformed, has invalid signature, or is otherwise invalid
            logger.warn("Invalid JWT token: " + ex.getMessage());
        } catch (Exception ex) {
            // General exception catch for unexpected errors during authentication setup
            logger.error("Could not set user authentication in security context", ex);
        }

        // Continue the filter chain (whether authenticated or not)
        filterChain.doFilter(request, response);
    }

    /**
     * Helper method to extract the JWT token from the Authorization header.
     *
     * @param request HTTP request
     * @return the JWT token string if present and starts with "Bearer ", else null
     */
    private String extractJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7); // Remove "Bearer " prefix
        }
        return null;
    }
}
