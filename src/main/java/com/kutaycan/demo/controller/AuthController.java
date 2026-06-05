package com.kutaycan.demo.controller;

import com.kutaycan.demo.dto.LoginRequest;
import com.kutaycan.demo.dto.RegisterRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

/**
 * Authentication Controller - Handles user login, logout, and registration
 * 
 * API Endpoints:
 * - POST /api/auth/login      - User login (POST with JSON body)
 * - GET  /api/auth/me         - Get current authenticated user info
 * - POST /api/auth/register   - User registration (placeholder)
 */
@Tag(name = "Authentication", description = "User authentication and session management endpoints")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

  @Autowired
  private AuthenticationManager authenticationManager;

  /**
   * User Login - authenticates the user with provided credentials
   * 
   * POST /api/auth/login
   * Request Body: {"username": "admin", "password": "123456"}
   * Response: {"message": "Login successful", "authenticated": true}
   */
  @Operation(
      summary = "User Login",
      description = "Authenticate a user with the provided username and password. Upon success, the user's authentication is set in SecurityContext."
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Login successful", content = @Content(schema = @Schema(implementation = String.class))),
      @ApiResponse(responseCode = "401", description = "Invalid username or password")
  })
  @PostMapping("/login")
  public ResponseEntity<String> login(@Parameter(description = "User credentials") @RequestBody LoginRequest request) {
    try {
      // Authenticate the user
      Authentication authentication = authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken(
              request.getUsername(),
              request.getPassword()
          )
      );

      // Set the authentication in SecurityContext
      SecurityContextHolder.getContext().setAuthentication(authentication);

      return ResponseEntity.ok("{\"message\": \"Login successful\", \"authenticated\": true}");
      
    } catch (Exception e) {
      return ResponseEntity.status(401).body("{\"error\": \"Invalid username or password\"}");
    }
  }

  /**
   * Get current authenticated user information
   * 
   * GET /api/auth/me
   * Returns: {"username": "user1", "authenticated": true} or {"username": "", "authenticated": false}
   */
  @Operation(
      summary = "Get Current User",
      description = "Returns information about the currently authenticated user."
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Success")
  })
  @GetMapping("/me")
  public ResponseEntity<String> getCurrentUser() {
    SecurityContext context = SecurityContextHolder.getContext();
    Authentication authentication = context.getAuthentication();
    
    String result;
    
    if (authentication != null && authentication.isAuthenticated()) {
      result = "{\"username\": \"" + authentication.getName() + "\", \"authenticated\": true}";
    } else {
      result = "{\"username\": \"\", \"authenticated\": false}";
    }
    
    return ResponseEntity.ok(result);
  }

  /**
   * User Registration (placeholder - needs implementation with password hashing)
   */
  @Operation(
      summary = "User Registration",
      description = "Endpoint for user registration (not yet implemented). Requires: validation, password hashing with BCrypt, saving to database, and token generation."
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Registration endpoint available")
  })
  @PostMapping("/register")
  public ResponseEntity<String> register(@Parameter(description = "User registration data") @RequestBody RegisterRequest request) {
    return ResponseEntity.ok("{\"message\": \"Registration endpoint available\"}");
  }

  /**
   * Request refresh token (placeholder)
   */
  @Operation(
      summary = "Token Refresh",
      description = "Endpoint for refreshing authentication tokens (not yet implemented)."
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Token refreshed"),
      @ApiResponse(responseCode = "401", description = "Not authenticated")
  })
  @PostMapping("/refresh")
  public ResponseEntity<String> refreshToken() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication != null && authentication.isAuthenticated()) {
      return ResponseEntity.ok("{\"message\": \"Token refreshed\", \"authenticated\": true}");
    }
    
    return ResponseEntity.status(401).body("{\"message\": \"Not authenticated\"}");
  }
}
