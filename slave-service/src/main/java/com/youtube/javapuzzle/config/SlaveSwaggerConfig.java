package com.youtube.javapuzzle.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SlaveSwaggerConfig {
    @Bean
    public GroupedOpenApi customOpenAPI() {
        return GroupedOpenApi.builder()
                .group("debezium-slave-mysql-api") // Specify a group name
                .packagesToScan("com.youtube.javapuzzle.controller") // Update with your package
                .build();
    }

    @Bean
    public OpenAPI slaveApiInfo() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Slave-Service")
                        .description("API documentation for Slave-Service")
                        .version("v1.0.0"));
    }

}
