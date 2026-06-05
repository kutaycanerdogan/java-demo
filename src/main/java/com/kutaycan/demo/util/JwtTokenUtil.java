package com.kutaycan.demo.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtTokenUtil {

  @Value("${spring.jwt.secret:demo_jwt_secret_key_change_in_production_32chars}")
  private String jwtSecret;

  @Value("${spring.jwt.expiration:86400000}")
  private int jwtExpirationMs;

  /**
   * Generate JWT token from Authentication object (jjwt 0.12.x API)
   */
  public String generateToken(Authentication authentication) {
    String userName = getUserName(authentication);
    
    return Jwts.builder()
      .setSubject(userName)
      .setIssuedAt(new Date())
      .setExpiration(new Date((new Date()).getTime() + jwtExpirationMs))
      .signWith(SignatureAlgorithm.HS512, this.jwtSecret)
      .compact();
  }

  /**
   * Get username from Authentication object
   */
  public String getUserName(Authentication authentication) {
    return authentication != null ? authentication.getName() : "";
  }

  /**
   * Get JWT token from request header (Bearer format: "Bearer <token>")
   */
  public String getTokenFromRequest(String authorizationHeader) {
    if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
      return authorizationHeader.substring(7);
    }
    return null;
  }

  /**
   * Validate JWT token and get username from claims (jjwt 0.12.x API)
   */
  public String getSubjectFromToken(String token) throws Exception {
    Claims claims = Jwts.parser().setSigningKey(this.jwtSecret).build()
        .parseClaimsJws(token).getBody();
    
    return claims.getSubject();
  }

  /**
   * Validate JWT token and extract claims (jjwt 0.12.x API)
   */
  public Claims validateToken(String token) throws Exception {
    return Jwts.parser().setSigningKey(this.jwtSecret).build()
        .parseClaimsJws(token).getBody();
  }

  /**
   * Simple validation check - returns true if signature is valid (even if expired)
   */
  public boolean validateTokenSimple(String token) {
    try {
      Claims claims = Jwts.parser().setSigningKey(this.jwtSecret).build()
          .parseClaimsJws(token).getBody();
      return true;
    } catch (UnsupportedJwtException e) {
      // Unsupported token type - rejected
      return false;
    } catch (IllegalArgumentException e) {
      // Empty claims - rejected
      return false;
    } catch (MalformedJwtException e) {
      // Invalid or malformed token - rejected
      return false;
    } catch (ExpiredJwtException e) {
      // Token is expired but signature is valid
      return true;
    } catch (Exception e) {
      // Other errors - treat as invalid
      return false;
    }
  }

  /**
   * Get username from claims
   */
  public String getUserNameFromClaims(Claims claims) {
    if (claims != null && claims.getSubject() != null) {
      return claims.getSubject();
    }
    return "";
  }
}
