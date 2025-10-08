package com.gamestore.gamestoreApi.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gamestore.gamestoreApi.dtos.EmpleadoRequestDTO;
import com.gamestore.gamestoreApi.dtos.EmpleadoResponseDTO;
import com.gamestore.gamestoreApi.services.EmpleadoServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final EmpleadoServices empleadoServices;

    public EmpleadoController(EmpleadoServices empleadoServices) {
        this.empleadoServices = empleadoServices;
    }

    // Crear nuevo empleado
    @PostMapping
    public ResponseEntity<EmpleadoResponseDTO> CrearNuevoEmpleado(@Valid @RequestBody EmpleadoRequestDTO dto) {
        EmpleadoResponseDTO nuevo = empleadoServices.CrearEmpleado(dto);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    // Listar todos los empleados
    @GetMapping
    public ResponseEntity<List<EmpleadoResponseDTO>> ObtenerEmpleados() {
        List<EmpleadoResponseDTO> lista = empleadoServices.ObtenerTodosLosEmpleados();
        return ResponseEntity.ok(lista);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> obtenerEmpleadoPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(empleadoServices.obtenerEmpleadoPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> actualizarEmpleado(
            @PathVariable Integer id,
            @Valid @RequestBody EmpleadoRequestDTO dto) {
        return ResponseEntity.ok(empleadoServices.actualizarEmpleado(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable Integer id) {
        empleadoServices.eliminarEmpleado(id);
        return ResponseEntity.noContent().build();
    }
}
