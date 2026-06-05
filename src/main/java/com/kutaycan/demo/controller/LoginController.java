package com.kutaycan.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {

  private final AuthenticationManager authenticationManager;

  public LoginController(AuthenticationManager authenticationManager) {
    this.authenticationManager = authenticationManager;
  }

  // Display login page
  @GetMapping("/login")
  public String login() {
    return "login";
  }

  // Handle form submissions - authenticate and redirect or show error
  @PostMapping("/login")
  public String handleLogin(
      HttpServletRequest request,
      HttpServletResponse response,
      Authentication authentication,
      Model model) {
    
    try {
      if (authentication.isAuthenticated()) {
        // Set the authenticated user in SecurityContext
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(
            authentication.getPrincipal(), null, authentication.getAuthorities()
        );
        
        org.springframework.security.core.context.SecurityContextHolder
            .getContext().setAuthentication(token);
        return "redirect:/api/products";
      }
      model.addAttribute("error", true);
      return "login";

    } catch (BadCredentialsException e) {
      model.addAttribute("invalidUsernameOrPassword", true);
      model.addAttribute("errorMessage", "Invalid username or password. Please try again.");
      return "login";
    }
  }
}
