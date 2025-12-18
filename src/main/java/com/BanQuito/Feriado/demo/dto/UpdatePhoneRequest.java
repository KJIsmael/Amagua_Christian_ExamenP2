package com.BanQuito.Feriado.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request para actualizar el número de teléfono de una sucursal")
public class UpdatePhoneRequest {

    @NotBlank(message = "El número de teléfono es obligatorio")
    @Size(min = 7, max = 20, message = "El número de teléfono debe tener entre 7 y 20 caracteres")
    @Schema(description = "Nuevo número de teléfono de la sucursal", example = "0997654321")
    private String phoneNumber;
}
