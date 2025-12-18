package com.BanQuito.Feriado.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request para crear una sucursal")
public class BranchRequest {

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "El correo electrónico debe tener un formato válido")
    @Schema(description = "Correo electrónico de la sucursal", example = "sucursal@banquito.com")
    private String emailAddress;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Schema(description = "Nombre de la sucursal", example = "Sucursal Centro")
    private String name;

    @NotBlank(message = "El número de teléfono es obligatorio")
    @Size(min = 7, max = 20, message = "El número de teléfono debe tener entre 7 y 20 caracteres")
    @Schema(description = "Número de teléfono de la sucursal", example = "0991234567")
    private String phoneNumber;
}
