package com.kutaycan.demo.filter;

import com.kutaycan.demo.util.JwtTokenUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * JWT Authentication Filter - extracts token from Bearer header and sets SecurityContext
 */
public class JwtAuthenticationFilter extends OncePerRequestFilter {

  private final JwtTokenUtil jwtTokenUtil;

  public JwtAuthenticationFilter(JwtTokenUtil jwtTokenUtil) {
    this.jwtTokenUtil = jwtTokenUtil;
  }

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
    final String authorizationHeader = request.getHeader("Authorization");

    // Skip if header doesn't start with Bearer (no JWT token in request)
    if (!StringUtils.hasText(authorizationHeader) || !authorizationHeader.startsWith("Bearer ")) {
      filterChain.doFilter(request, response);
      return;
    }

    String jwtToken = null;
    try {
      // Extract JWT token from "Bearer <token>" header
      final String[] parts = authorizationHeader.split(" ");
      if (parts.length == 2) {
        jwtToken = parts[1];
        
        // Validate JWT token by extracting claims to get username
        String username = jwtTokenUtil.getSubjectFromToken(jwtToken);

        // Set Authentication in SecurityContext
        UsernamePasswordAuthenticationToken authentication =
            new UsernamePasswordAuthenticationToken(username, null);
        SecurityContextHolder.getContext().setAuthentication(authentication);

      } else {
        throw new ServletException("Invalid Authorization header format");
      }

    } catch (Exception e) {
      // Log error silently - invalid token will result in 401 from the endpoint
    }

    filterChain.doFilter(request, response);
  }
}
