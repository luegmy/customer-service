package com.gage.customer.service.config;

import com.gage.customer.service.dto.ErrorResponseDTO;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.Schema;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Customer Service API")
                        .version("2.0.0")
                        .description("Documentación de la API Customer Service"))
                .addSecurityItem(new SecurityRequirement().addList("BearerAuth"))
                .components(new Components()
                        .addSecuritySchemes("BearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT"))
                        .addResponses("401", new ApiResponse()
                                .description("Token inválido o expirado")
                                .content(new Content()
                                        .addMediaType("application/json",
                                                new io.swagger.v3.oas.models.media.MediaType()
                                                        .schema(new Schema<ErrorResponseDTO>()
                                                                .$ref("#/components/schemas/ErrorResponseDTO")))))
                        .addResponses("403", new ApiResponse()
                                .description("Acceso denegado")
                                .content(new Content()
                                        .addMediaType("application/json",
                                                new io.swagger.v3.oas.models.media.MediaType()
                                                        .schema(new Schema<ErrorResponseDTO>()
                                                                .$ref("#/components/schemas/ErrorResponseDTO"))))));
    }
}



