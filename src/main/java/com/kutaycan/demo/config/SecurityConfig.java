package com.kutaycan.demo.config;

import com.kutaycan.demo.filter.JwtAuthenticationFilter; // Filtreni import et
import com.kutaycan.demo.util.JwtTokenUtil; // Token util sınıfını import et
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter; // Bunu ekle

@Configuration
@EnableWebSecurity
public class SecurityConfig {

  private final JwtTokenUtil jwtTokenUtil;

  public SecurityConfig(JwtTokenUtil jwtTokenUtil) {
    this.jwtTokenUtil = jwtTokenUtil;
  }

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http.csrf(csrf -> csrf
        .csrfTokenRepository(org.springframework.security.web.csrf.CookieCsrfTokenRepository.withHttpOnlyFalse()));

    http.formLogin(f -> f.loginPage("/login")
        .defaultSuccessUrl("/api/products", true)
        .failureUrl("/login?error=true"));

    http.logout(l -> l.logoutUrl("/api/auth/logout")
        .invalidateHttpSession(true));

    http.authorizeHttpRequests(auth -> auth
        .requestMatchers("/", "/css/**", "/images/**").permitAll()
        .requestMatchers("/h2-console/**").permitAll()
        .requestMatchers("/login", "/logout").permitAll()
        .requestMatchers(HttpMethod.POST, "/api/auth/login", "/api/auth/register").permitAll()
        .requestMatchers("/api/products/**").hasAnyRole("USER", "ADMIN")
        .requestMatchers("/api/categories/**").hasAnyRole("USER", "ADMIN")
        .requestMatchers("/api/auth/me").authenticated()
        .anyRequest().authenticated());

    http.addFilterBefore(new JwtAuthenticationFilter(jwtTokenUtil), UsernamePasswordAuthenticationFilter.class);

    return http.build();
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public AuthenticationManager authenticationManager(
      org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration config)
      throws Exception {
    return config.getAuthenticationManager();
  }
}