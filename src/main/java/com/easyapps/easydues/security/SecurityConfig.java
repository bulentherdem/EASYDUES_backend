package com.easyapps.easydues.security;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
@EnableGlobalMethodSecurity(prePostEnabled = true) // Enables method-level security with @PreAuthorize, etc.
public class SecurityConfig {

    @Value("${authentication.internal-api-key}")
    private String internalApiKey;

    private final RequestLoggingFilter requestLoggingFilter;

    private final JwtUtil jwtUtil;
    
    private final CustomUserDetailsService customUserDetailsService;
    
    // Constructor injection for required dependencies
    public SecurityConfig(CustomUserDetailsService userDetailsService,
                          RequestLoggingFilter requestLoggingFilter,
                          JwtUtil jwtUtil) {
        this.requestLoggingFilter = requestLoggingFilter;
        this.jwtUtil = jwtUtil;
        this.customUserDetailsService = userDetailsService;
    }

    // Expose AuthenticationManager as a bean from AuthenticationConfiguration
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    // CORS configuration bean: Allow all origins and methods
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                    .allowedOrigins("*")
                    .allowedMethods("*");
            }
        };
    }

    // Bean for Internal API Authentication Filter, initialized with internal API key
    @Bean
    public InternalApiAuthenticationFilter internalApiAuthenticationFilter() {
        return new InternalApiAuthenticationFilter(internalApiKey);
    }


    // Security filter chain configuration
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .cors().and().csrf().disable() // Enable CORS and disable CSRF protection (typically for stateless APIs)
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS) // Use stateless session; no HTTP session
            )

            .exceptionHandling(ex -> ex
                .authenticationEntryPoint((request, response, authException) -> {
                    // Return 401 Unauthorized for unauthenticated requests
                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, authException.getMessage());
                })
            )

            // Authorization rules for URL patterns
            .authorizeRequests(authorize -> authorize
                .antMatchers("/api/auth/**").permitAll()
                //.antMatchers("/api/manager/**").hasRole("MANAGER")  // restrict manager endpoints to MANAGER role
               // .anyRequest().authenticated() // All other requests require authentication
            )
           // .anonymous().disable()  // <----- Disable anonymous access

	        // Filter order is important:
	        .addFilterBefore(internalApiAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class)
	        .addFilterBefore(jwtAuthorizationFilter(), UsernamePasswordAuthenticationFilter.class)
	        .addFilterAfter(requestLoggingFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
    
    @Bean
    public JwtAuthorizationFilter jwtAuthorizationFilter() {
        return new JwtAuthorizationFilter(jwtUtil, customUserDetailsService);
    }
}
