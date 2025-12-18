package com.BanQuito.Feriado.demo.dto;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respuesta con información de un feriado")
public class BranchHolidayResponse {

    @Schema(description = "Fecha del feriado", example = "2025-12-25")
    private LocalDate date;

    @Schema(description = "Nombre del feriado", example = "Navidad")
    private String name;
}
