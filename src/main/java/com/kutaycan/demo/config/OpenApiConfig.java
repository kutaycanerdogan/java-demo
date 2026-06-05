package com.kutaycan.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI Configuration for Swagger UI documentation
 */
@Configuration
public class OpenApiConfig {

  /**
   * Configure the global OpenAPI object with application metadata
   */
  @Bean
  public OpenAPI customOpenAPI() {
    return new OpenAPI()
      .info(new Info()
        .title("Demo Application API")
        .description("Spring Boot REST API for Product and User Management")
        .version("1.0")
        .contact(new Contact()
          .name("Demo Team")
          .url("https://github.com/kutaycanerdogan/java-demo"))
      );
  }
}
