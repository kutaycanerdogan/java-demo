package com.kutaycan.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http.csrf().csrfTokenRepository(org.springframework.security.web.csrf.CookieCsrfTokenRepository.withHttpOnlyFalse());
    
    // Form login configuration  
    http.formLogin(f -> f.loginPage("/login")
        .defaultSuccessUrl("/api/products", true)
        .failureUrl("/login?error=true"));

    // Logout configuration (chained with form login)
        http.logout(l -> l.logoutUrl("/api/auth/logout")
          .invalidateHttpSession(true));
        
    // Permit all endpoints
      http.authorizeHttpRequests(auth -> auth
        .requestMatchers("/", "/css/**", "/images/**").permitAll()
        .requestMatchers("/h2-console/**").permitAll()
        .requestMatchers("/login", "/logout").permitAll()
        .requestMatchers(HttpMethod.POST, "/api/auth/login", "/api/auth/register").permitAll()
        // Protected API endpoints require USER or ADMIN role
        .requestMatchers("/api/products/**").hasAnyRole("USER", "ADMIN")
        .requestMatchers("/api/categories/**").hasAnyRole("USER", "ADMIN")
        // Auth me endpoint requires authenticated user
        .requestMatchers("/api/auth/me").authenticated()

        // All other requests require authentication
        .anyRequest().authenticated());
      
    return http.build();
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public AuthenticationManager authenticationManager(org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration config) throws Exception {
    return config.getAuthenticationManager();
  }
}
