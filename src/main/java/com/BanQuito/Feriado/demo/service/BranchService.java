package com.BanQuito.Feriado.demo.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.BanQuito.Feriado.demo.dto.BranchHolidayRequest;
import com.BanQuito.Feriado.demo.dto.BranchHolidayResponse;
import com.BanQuito.Feriado.demo.dto.BranchRequest;
import com.BanQuito.Feriado.demo.dto.BranchResponse;
import com.BanQuito.Feriado.demo.dto.HolidayCheckResponse;
import com.BanQuito.Feriado.demo.dto.UpdatePhoneRequest;
import com.BanQuito.Feriado.demo.exception.BranchNotFoundException;
import com.BanQuito.Feriado.demo.exception.HolidayAlreadyExistsException;
import com.BanQuito.Feriado.demo.exception.HolidayNotFoundException;
import com.BanQuito.Feriado.demo.model.Branch;
import com.BanQuito.Feriado.demo.model.BranchHoliday;
import com.BanQuito.Feriado.demo.repository.BranchRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class BranchService {

    private final BranchRepository branchRepository;

    public List<BranchResponse> getAllBranches() {
        log.info("Obteniendo listado de todas las sucursales");
        List<Branch> branches = branchRepository.findAll();
        log.info("Se encontraron {} sucursales", branches.size());
        return branches.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    public BranchResponse createBranch(BranchRequest request) {
        log.info("Creando nueva sucursal con nombre: {}", request.getName());
        
        Branch branch = new Branch();
        branch.setEmailAddress(request.getEmailAddress());
        branch.setName(request.getName());
        branch.setPhoneNumber(request.getPhoneNumber());
        branch.setState("ACTIVE");
        branch.setCreationDate(LocalDateTime.now());
        branch.setLastModifiedDate(LocalDateTime.now());
        branch.setBranchHolidays(new ArrayList<>());
        
        Branch savedBranch = branchRepository.save(branch);
        log.info("Sucursal creada exitosamente con ID: {}", savedBranch.getId());
        
        return mapToResponse(savedBranch);
    }

    public BranchResponse getBranchById(String id) {
        log.info("Buscando sucursal con ID: {}", id);
        Branch branch = branchRepository.findById(id)
            .orElseThrow(() -> new BranchNotFoundException("Sucursal no encontrada con ID: " + id));
        log.info("Sucursal encontrada: {}", branch.getName());
        return mapToResponse(branch);
    }

    public BranchResponse updatePhoneNumber(String id, UpdatePhoneRequest request) {
        log.info("Actualizando número de teléfono de sucursal con ID: {}", id);
        
        Branch branch = branchRepository.findById(id)
            .orElseThrow(() -> new BranchNotFoundException("Sucursal no encontrada con ID: " + id));
        
        String oldPhone = branch.getPhoneNumber();
        branch.setPhoneNumber(request.getPhoneNumber());
        branch.setLastModifiedDate(LocalDateTime.now());
        
        Branch updatedBranch = branchRepository.save(branch);
        log.info("Número de teléfono actualizado de {} a {}", oldPhone, request.getPhoneNumber());
        
        return mapToResponse(updatedBranch);
    }

    public BranchResponse addHoliday(String branchId, BranchHolidayRequest request) {
        log.info("Agregando feriado {} a sucursal con ID: {}", request.getDate(), branchId);
        
        Branch branch = branchRepository.findById(branchId)
            .orElseThrow(() -> new BranchNotFoundException("Sucursal no encontrada con ID: " + branchId));
        
        boolean holidayExists = branch.getBranchHolidays().stream()
            .anyMatch(h -> h.getDate().equals(request.getDate()));
        
        if (holidayExists) {
            throw new HolidayAlreadyExistsException("Ya existe un feriado para la fecha: " + request.getDate());
        }
        
        BranchHoliday holiday = new BranchHoliday();
        holiday.setDate(request.getDate());
        holiday.setName(request.getName());
        
        branch.getBranchHolidays().add(holiday);
        branch.setLastModifiedDate(LocalDateTime.now());
        
        Branch updatedBranch = branchRepository.save(branch);
        log.info("Feriado agregado exitosamente: {} - {}", request.getDate(), request.getName());
        
        return mapToResponse(updatedBranch);
    }

    public BranchResponse deleteHoliday(String branchId, LocalDate date) {
        log.info("Eliminando feriado {} de sucursal con ID: {}", date, branchId);
        
        Branch branch = branchRepository.findById(branchId)
            .orElseThrow(() -> new BranchNotFoundException("Sucursal no encontrada con ID: " + branchId));
        
        boolean removed = branch.getBranchHolidays().removeIf(h -> h.getDate().equals(date));
        
        if (!removed) {
            throw new HolidayNotFoundException("No se encontró feriado para la fecha: " + date);
        }
        
        branch.setLastModifiedDate(LocalDateTime.now());
        Branch updatedBranch = branchRepository.save(branch);
        log.info("Feriado eliminado exitosamente para la fecha: {}", date);
        
        return mapToResponse(updatedBranch);
    }

    public List<BranchHolidayResponse> getHolidaysByBranch(String branchId) {
        log.info("Obteniendo feriados de sucursal con ID: {}", branchId);
        
        Branch branch = branchRepository.findById(branchId)
            .orElseThrow(() -> new BranchNotFoundException("Sucursal no encontrada con ID: " + branchId));
        
        List<BranchHolidayResponse> holidays = branch.getBranchHolidays().stream()
            .map(this::mapToHolidayResponse)
            .collect(Collectors.toList());
        
        log.info("Se encontraron {} feriados para la sucursal", holidays.size());
        return holidays;
    }

    public HolidayCheckResponse checkIfHoliday(String branchId, LocalDate date) {
        log.info("Verificando si {} es feriado en sucursal con ID: {}", date, branchId);
        
        Branch branch = branchRepository.findById(branchId)
            .orElseThrow(() -> new BranchNotFoundException("Sucursal no encontrada con ID: " + branchId));
        
        BranchHoliday holiday = branch.getBranchHolidays().stream()
            .filter(h -> h.getDate().equals(date))
            .findFirst()
            .orElse(null);
        
        if (holiday != null) {
            log.info("La fecha {} es un feriado: {}", date, holiday.getName());
            return new HolidayCheckResponse(true, 
                "La fecha " + date + " es un feriado: " + holiday.getName());
        } else {
            log.info("La fecha {} no es un feriado en esta sucursal", date);
            return new HolidayCheckResponse(false, 
                "La fecha " + date + " no es un feriado en esta sucursal");
        }
    }

    private BranchResponse mapToResponse(Branch branch) {
        BranchResponse response = new BranchResponse();
        response.setId(branch.getId());
        response.setEmailAddress(branch.getEmailAddress());
        response.setName(branch.getName());
        response.setPhoneNumber(branch.getPhoneNumber());
        response.setState(branch.getState());
        response.setCreationDate(branch.getCreationDate());
        response.setLastModifiedDate(branch.getLastModifiedDate());
        response.setBranchHolidays(branch.getBranchHolidays().stream()
            .map(this::mapToHolidayResponse)
            .collect(Collectors.toList()));
        return response;
    }

    private BranchHolidayResponse mapToHolidayResponse(BranchHoliday holiday) {
        return new BranchHolidayResponse(holiday.getDate(), holiday.getName());
    }
}
