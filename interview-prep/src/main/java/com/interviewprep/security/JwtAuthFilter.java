package com.interviewprep.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;
    @Override
protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain
) throws ServletException, IOException {

    String path = request.getServletPath();

    if (
            path.startsWith("/auth")
            ||
            path.startsWith("/swagger-ui")
            ||
            path.startsWith("/v3/api-docs")
    ) {

        filterChain.doFilter(request, response);

        return;
    }

    String authHeader =
            request.getHeader("Authorization");

    if (
            authHeader == null
            ||
            !authHeader.startsWith("Bearer ")
    ) {

        filterChain.doFilter(request, response);

        return;
    }

    String token = authHeader.substring(7);

    String email =
            jwtService.extractEmail(token);

    if (
            email != null
            &&
            SecurityContextHolder
                    .getContext()
                    .getAuthentication() == null
    ) {

        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(
                        email,
                        null,
                        Collections.singletonList(
                                new SimpleGrantedAuthority("ROLE_USER")
                        )
                );

        authenticationToken.setDetails(
                new WebAuthenticationDetailsSource()
                        .buildDetails(request)
        );

        SecurityContextHolder
                .getContext()
                .setAuthentication(authenticationToken);
    }

    filterChain.doFilter(request, response);
}
}