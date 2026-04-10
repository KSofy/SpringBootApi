package com.ejemplo.demo.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Saludos - Workshop Spring Boot")
                        .version("1.0")
                        .description("Documentación de la API de saludos para el taller.")
                        .contact(new Contact()
                                .name("Kathaya Sofia Melgar Marroquin")
                                .email("kmelgarm2@miumg.edu.gt")));
    }
}