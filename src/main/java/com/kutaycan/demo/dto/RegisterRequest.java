package com.kutaycan.demo.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Registration request DTO for API user registration
 */
public class RegisterRequest {

  @NotBlank(message = "Username is required")
  private String username;

  @NotBlank(message = "Password is required")
  private String password;

  // Constructors
  public RegisterRequest() {} // Empty constructor for JSON deserialization

  public RegisterRequest(String username, String password) {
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
