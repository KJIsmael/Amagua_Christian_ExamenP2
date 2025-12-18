package com.BanQuito.Feriado.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.BanQuito.Feriado.demo.dto.BranchHolidayRequest;
import com.BanQuito.Feriado.demo.dto.BranchHolidayResponse;
import com.BanQuito.Feriado.demo.dto.BranchRequest;
import com.BanQuito.Feriado.demo.dto.BranchResponse;
import com.BanQuito.Feriado.demo.dto.HolidayCheckResponse;
import com.BanQuito.Feriado.demo.dto.UpdatePhoneRequest;
import com.BanQuito.Feriado.demo.service.BranchService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/branches")
@RequiredArgsConstructor
@Tag(name = "Sucursales", description = "API para gestión de sucursales y feriados de BanQuito")
public class BranchController {

    private final BranchService branchService;

    @Operation(summary = "Obtener todas las sucursales", 
               description = "Retorna un listado de todas las sucursales registradas en el sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Listado de sucursales obtenido exitosamente",
                     content = @Content(mediaType = "application/json", 
                     schema = @Schema(implementation = BranchResponse.class)))
    })
    @GetMapping
    public ResponseEntity<List<BranchResponse>> getAllBranches() {
        log.info("API: Solicitud para obtener todas las sucursales");
        List<BranchResponse> branches = branchService.getAllBranches();
        log.info("API: Retornando {} sucursales", branches.size());
        return ResponseEntity.ok(branches);
    }

    @Operation(summary = "Crear una sucursal", 
               description = "Crea una nueva sucursal sin feriados")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Sucursal creada exitosamente",
                     content = @Content(mediaType = "application/json", 
                     schema = @Schema(implementation = BranchResponse.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    @PostMapping
    public ResponseEntity<BranchResponse> createBranch(
            @Valid @RequestBody BranchRequest request) {
        log.info("API: Solicitud para crear sucursal: {}", request.getName());
        BranchResponse response = branchService.createBranch(request);
        log.info("API: Sucursal creada con ID: {}", response.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Obtener sucursal por ID", 
               description = "Retorna la información de una sucursal específica por su ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Sucursal encontrada",
                     content = @Content(mediaType = "application/json", 
                     schema = @Schema(implementation = BranchResponse.class))),
        @ApiResponse(responseCode = "404", description = "Sucursal no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<BranchResponse> getBranchById(
            @Parameter(description = "ID de la sucursal") @PathVariable String id) {
        log.info("API: Solicitud para obtener sucursal con ID: {}", id);
        BranchResponse response = branchService.getBranchById(id);
        log.info("API: Sucursal encontrada: {}", response.getName());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Modificar número de teléfono de sucursal", 
               description = "Actualiza únicamente el número de teléfono de una sucursal y su fecha de modificación")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Número de teléfono actualizado exitosamente",
                     content = @Content(mediaType = "application/json", 
                     schema = @Schema(implementation = BranchResponse.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "404", description = "Sucursal no encontrada")
    })
    @PatchMapping("/{id}/phone")
    public ResponseEntity<BranchResponse> updatePhoneNumber(
            @Parameter(description = "ID de la sucursal") @PathVariable String id,
            @Valid @RequestBody UpdatePhoneRequest request) {
        log.info("API: Solicitud para actualizar teléfono de sucursal ID: {}", id);
        BranchResponse response = branchService.updatePhoneNumber(id, request);
        log.info("API: Teléfono actualizado para sucursal: {}", response.getName());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Crear feriado para una sucursal", 
               description = "Agrega un nuevo feriado a una sucursal específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Feriado creado exitosamente",
                     content = @Content(mediaType = "application/json", 
                     schema = @Schema(implementation = BranchResponse.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "404", description = "Sucursal no encontrada"),
        @ApiResponse(responseCode = "409", description = "Ya existe un feriado para esa fecha")
    })
    @PostMapping("/{id}/holidays")
    public ResponseEntity<BranchResponse> addHoliday(
            @Parameter(description = "ID de la sucursal") @PathVariable String id,
            @Valid @RequestBody BranchHolidayRequest request) {
        log.info("API: Solicitud para agregar feriado {} a sucursal ID: {}", request.getDate(), id);
        BranchResponse response = branchService.addHoliday(id, request);
        log.info("API: Feriado agregado exitosamente a sucursal: {}", response.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Eliminar feriado de una sucursal", 
               description = "Elimina un feriado específico de una sucursal por su fecha")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Feriado eliminado exitosamente",
                     content = @Content(mediaType = "application/json", 
                     schema = @Schema(implementation = BranchResponse.class))),
        @ApiResponse(responseCode = "404", description = "Sucursal o feriado no encontrado")
    })
    @DeleteMapping("/{id}/holidays/{date}")
    public ResponseEntity<BranchResponse> deleteHoliday(
            @Parameter(description = "ID de la sucursal") @PathVariable String id,
            @Parameter(description = "Fecha del feriado (formato: yyyy-MM-dd)") 
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        log.info("API: Solicitud para eliminar feriado {} de sucursal ID: {}", date, id);
        BranchResponse response = branchService.deleteHoliday(id, date);
        log.info("API: Feriado eliminado exitosamente de sucursal: {}", response.getName());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Obtener todos los feriados de una sucursal", 
               description = "Retorna la lista de todos los feriados registrados para una sucursal")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de feriados obtenida exitosamente",
                     content = @Content(mediaType = "application/json", 
                     schema = @Schema(implementation = BranchHolidayResponse.class))),
        @ApiResponse(responseCode = "404", description = "Sucursal no encontrada")
    })
    @GetMapping("/{id}/holidays")
    public ResponseEntity<List<BranchHolidayResponse>> getHolidaysByBranch(
            @Parameter(description = "ID de la sucursal") @PathVariable String id) {
        log.info("API: Solicitud para obtener feriados de sucursal ID: {}", id);
        List<BranchHolidayResponse> holidays = branchService.getHolidaysByBranch(id);
        log.info("API: Retornando {} feriados", holidays.size());
        return ResponseEntity.ok(holidays);
    }

    @Operation(summary = "Verificar si una fecha es feriado", 
               description = "Verifica si una fecha dada es un feriado en una sucursal específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Verificación realizada exitosamente",
                     content = @Content(mediaType = "application/json", 
                     schema = @Schema(implementation = HolidayCheckResponse.class))),
        @ApiResponse(responseCode = "404", description = "Sucursal no encontrada")
    })
    @GetMapping("/{id}/holidays/check")
    public ResponseEntity<HolidayCheckResponse> checkIfHoliday(
            @Parameter(description = "ID de la sucursal") @PathVariable String id,
            @Parameter(description = "Fecha a verificar (formato: yyyy-MM-dd)") 
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        log.info("API: Solicitud para verificar si {} es feriado en sucursal ID: {}", date, id);
        HolidayCheckResponse response = branchService.checkIfHoliday(id, date);
        log.info("API: Resultado de verificación: {}", response.isHoliday());
        return ResponseEntity.ok(response);
    }
}
