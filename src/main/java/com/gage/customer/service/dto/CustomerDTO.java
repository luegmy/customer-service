package com.gage.customer.service.dto;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@SuppressFBWarnings
public class CustomerDTO {
    @NotEmpty(message = "El número de documento no puede ser vacío")
    @Size(min = 8, max = 8, message = "El tamaño del número de documento es 8")
    private String numberId;
    @NotEmpty(message = "El nombre no puede ser vacío")
    private String firstName;
    @NotEmpty(message = "El apellido no puede ser vacío")
    private String lastName;
    @NotEmpty(message = "el correo no puede estar vacío")
    @Email(message = "no es un dirección de correo bien formada")
    private String email;
    private String photoUrl;
    private String state;
    @NotNull(message = "la región no puede ser vacia")
    private RegionDTO region;
}
