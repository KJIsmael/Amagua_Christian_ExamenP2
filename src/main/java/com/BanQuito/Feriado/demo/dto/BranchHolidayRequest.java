package com.BanQuito.Feriado.demo.dto;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request para crear un feriado")
public class BranchHolidayRequest {

    @NotNull(message = "La fecha del feriado es obligatoria")
    @Schema(description = "Fecha del feriado", example = "2025-12-25")
    private LocalDate date;

    @NotBlank(message = "El nombre del feriado es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre del feriado debe tener entre 2 y 100 caracteres")
    @Schema(description = "Nombre del feriado", example = "Navidad")
    private String name;
}
