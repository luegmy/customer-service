package com.gage.customer.service.config.exception;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gage.customer.service.dto.ErrorResponseDTO;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class JwtExceptionHandler {

    public void handle(HttpServletResponse response, Exception e, String errorCode) throws IOException {

        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                errorCode,
                HttpStatus.UNAUTHORIZED.value(),
                e.getMessage()
                );

        response.getWriter().write(new ObjectMapper().writeValueAsString(errorResponse));
        response.getWriter().flush();
        response.getWriter().close();
    }
}

