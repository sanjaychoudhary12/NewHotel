package com.Transylvania.Hotel.config;


import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI hotelAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Hotel API")
                        .description("Hotel Room Booking System")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Hotel")
                                .email("admin@hotel.com")))
                // ✅ adds lock icon to every endpoint
                .addSecurityItem(new SecurityRequirement()
                        .addList("Bearer Authentication"))
                // ✅ adds Authorize button at top
                .components(new Components()
                        .addSecuritySchemes("Bearer Authentication",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Paste your JWT token here")));
    }
}

