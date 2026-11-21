package com.travelsphere.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI travelSphereOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("TravelSphere Tourism Discovery API")
                        .description("REST API for TravelSphere — A tourism-first nearby discovery platform providing places discovery, routing, itineraries, reviews, and authentication.")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("TravelSphere Engineering Team")
                                .email("dev@travelsphere.com")
                                .url("https://travelsphere.com"))
                        .license(new License().name("Apache 2.0").url("https://springdoc.org")))
                .addSecurityItem(new SecurityRequirement().addList("BearerAuth"))
                .components(new Components()
                        .addSecuritySchemes("BearerAuth",
                                new SecurityScheme()
                                        .name("BearerAuth")
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Enter your JWT access token retrieved from /api/v1/auth/login or /api/v1/auth/register")));
    }
}
