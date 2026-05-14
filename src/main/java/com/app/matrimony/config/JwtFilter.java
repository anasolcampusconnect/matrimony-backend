package com.app.matrimony.config;

import com.app.matrimony.entity.MatrimonyUser;
import com.app.matrimony.repository.LogoutTokenRepository;
import com.app.matrimony.repository.UserRepository;
import com.app.matrimony.service.JwtService;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final LogoutTokenRepository logoutTokenRepository;
    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String authHeader =
                request.getHeader("Authorization");

        // Check Bearer Token
        if (authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        // Validate JWT
        if (!jwtService.isTokenValid(token)) {

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

            response.getWriter().write("Invalid JWT Token");

            return;
        }
        String path = request.getRequestURI();

        boolean isLogoutApi =
                path.equals("/api/user/logout");

        if (!isLogoutApi &&
                logoutTokenRepository.existsByToken(token)) {

            response.setStatus(
                    HttpServletResponse.SC_UNAUTHORIZED
            );

            response.getWriter()
                    .write("Token Expired");

            return;
        }

        // Extract Claims
        Claims claims = jwtService.extractClaims(token);

        String profileId = claims.getSubject();

        String phoneNumber = claims.get("phoneNumber", String.class);

        String role = claims.get("role", String.class);

        Long id = claims.get("id", Long.class);
        MatrimonyUser user = userRepository.findByProfileId(profileId)
                        .orElseThrow(() -> new RuntimeException("User Not Found"));
        if (!isLogoutApi &&
                !Boolean.TRUE.equals(user.getActive())) {

            response.setStatus(
                    HttpServletResponse.SC_UNAUTHORIZED
            );

            response.getWriter()
                    .write("User Logged Out");

            return;
        }


        // Custom User Principal
        JwtUserDetails userDetails =
                JwtUserDetails.builder()
                        .id(id)
                        .profileId(profileId)
                        .phoneNumber(phoneNumber)
                        .role(role)
                        .build();

        // Authentication Object
        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        Collections.singletonList(
                                new SimpleGrantedAuthority("ROLE_" + role)
                        )
                );

        // Store In SecurityContextHolder
        SecurityContextHolder
                .getContext()
                .setAuthentication(authentication);

        filterChain.doFilter(request, response);
    }
}