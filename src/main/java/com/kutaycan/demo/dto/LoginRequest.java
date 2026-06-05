package com.kutaycan.demo.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Login request DTO for API authentication
 */
public class LoginRequest {

  @NotBlank(message = "Username is required")
  private String username;

  @NotBlank(message = "Password is required")
  private String password;

  // Constructors
  public LoginRequest() {} // Empty constructor for JSON deserialization

  public LoginRequest(String username, String password) {
    this.username = username;
    this.password = password;
  }

  // Getters and Setters
  @NotBlank(message = "Username is required")
  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  @NotBlank(message = "Password is required")
  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }
}
