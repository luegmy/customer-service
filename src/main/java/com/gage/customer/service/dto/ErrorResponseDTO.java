package com.gage.customer.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(description = "Estructura estándar para respuestas de error")
public class ErrorResponseDTO {
    @Schema(description = "Código de donde sucedio el error", example = "BD001")
    private String code;
    @Schema(description = "Código de estado HTTP", example = "401")
    private int status;
    @Schema(description = "Mensaje de error", example = "Token inválido")
    private String message;
}
