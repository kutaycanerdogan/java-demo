package com.kutaycan.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam; // Bunu eklemeyi unutmayın

@Controller
public class LoginController {

  private final AuthenticationManager authenticationManager;

  public java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LoginController.class.getName());

  public LoginController(AuthenticationManager authenticationManager) {
    this.authenticationManager = authenticationManager;
  }

  @GetMapping("/login")
  public String login() {
    return "login";
  }

  @PostMapping("/login")
  public String handleLogin(
      @RequestParam("username") String username, // Formdan gelen veriyi yakalıyoruz
      @RequestParam("password") String password, // Formdan gelen veriyi yakalıyoruz
      Model model) {

    // TEMEL TEST: Buraya bir breakpoint koyun!
    logger.info("Login isteği geldi: " + username);

    try {
      // 1. Kullanıcı adı ve şifre ile bir token oluşturuyoruz
      UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username,
          password);

      // 2. AuthenticationManager üzerinden doğrulamayı zorluyoruz
      Authentication authentication = authenticationManager.authenticate(authenticationToken);

      // 3. Başarılıysa SecurityContext'e kaydediyoruz
      SecurityContextHolder.getContext().setAuthentication(authentication);

      return "redirect:/api/products";

    } catch (BadCredentialsException e) {
      // Hatalı giriş durumunda sayfaya hata mesajı gönderiyoruz
      model.addAttribute("invalidUsernameOrPassword", true);
      model.addAttribute("errorMessage", "Invalid username or password. Please try again.");
      return "login";
    }
  }
}