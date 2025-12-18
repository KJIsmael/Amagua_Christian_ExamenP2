package com.BanQuito.Feriado.demo.dto;

import java.time.LocalDateTime;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respuesta con información de una sucursal")
public class BranchResponse {

    @Schema(description = "Identificador único de la sucursal", example = "507f1f77bcf86cd799439011")
    private String id;

    @Schema(description = "Correo electrónico de la sucursal", example = "sucursal@banquito.com")
    private String emailAddress;

    @Schema(description = "Nombre de la sucursal", example = "Sucursal Centro")
    private String name;

    @Schema(description = "Número de teléfono de la sucursal", example = "0991234567")
    private String phoneNumber;

    @Schema(description = "Estado de la sucursal", example = "ACTIVE")
    private String state;

    @Schema(description = "Fecha de creación de la sucursal")
    private LocalDateTime creationDate;

    @Schema(description = "Fecha de última modificación de la sucursal")
    private LocalDateTime lastModifiedDate;

    @Schema(description = "Lista de feriados de la sucursal")
    private List<BranchHolidayResponse> branchHolidays;
}
