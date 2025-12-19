package com.sujith.springWeb.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI carAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Car API Documentation")
                        .description("API for managing car database")
                        .version("1.0.0"));
    }
}
