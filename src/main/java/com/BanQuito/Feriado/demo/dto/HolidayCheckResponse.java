package com.BanQuito.Feriado.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respuesta de verificación de feriado")
public class HolidayCheckResponse {

    @Schema(description = "Indica si la fecha es un feriado", example = "true")
    private boolean isHoliday;

    @Schema(description = "Mensaje descriptivo", example = "La fecha 2025-12-25 es un feriado: Navidad")
    private String message;
}
