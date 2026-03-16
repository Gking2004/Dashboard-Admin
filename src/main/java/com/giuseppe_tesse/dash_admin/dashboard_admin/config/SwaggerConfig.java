package com.giuseppe_tesse.dash_admin.dashboard_admin.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Dashboard Admin API")
                        .version("1.0")
                        .description("API REST per la gestione della dashboard amministrativa")
                        .contact(new Contact()
                                .name("Giuseppe Tesse")
                                .email("giuseppe@example.com")));
    }
}
