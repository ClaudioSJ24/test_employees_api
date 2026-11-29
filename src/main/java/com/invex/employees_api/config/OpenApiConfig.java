package com.invex.employees_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI employeesOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Employees API")
                        .version("1.0.0")
                        .description("Operations for managing employees"));
    }
}