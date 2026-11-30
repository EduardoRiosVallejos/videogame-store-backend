package com.tecnm.merida.videogamestore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

@OpenAPIDefinition(
        info = @Info(
                title = "Video Game Store API",
                version = "1.0",
                description = "REST API for managing a video game store"
        )
)
@SecurityScheme(
        name = "Bearer Authentication",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)

@SpringBootApplication
public class VideogameStoreBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(VideogameStoreBackendApplication.class, args);
    }

}
