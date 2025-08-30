package com.easyapps.easydues.security;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger("ACCESS_LOGGER");

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
                                    throws ServletException, IOException {
        long start = System.currentTimeMillis();

        filterChain.doFilter(request, response);

        long duration = System.currentTimeMillis() - start;

        String user = (request.getUserPrincipal() != null) ? request.getUserPrincipal().getName() : "anonymous";
        String method = request.getMethod();
        String path = request.getRequestURI();
        int status = response.getStatus();
        String ip = request.getRemoteAddr();

        logger.info("User={} | Method={} | Path={} | Status={} | IP={} | Duration={}ms",
                user, method, path, status, ip, duration);
    }
}
