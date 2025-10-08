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

import com.gamestore.gamestoreApi.dtos.MembresiaRequestDTO;
import com.gamestore.gamestoreApi.dtos.MembresiaResponseDTO;
import com.gamestore.gamestoreApi.services.MembresiaServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/membresias")
public class MembresiaController {

    private final MembresiaServices membresiaServices;

    public MembresiaController(MembresiaServices membresiaServices){
        this.membresiaServices = membresiaServices;
    }

    // Crear nueva membresía
    @PostMapping
    public ResponseEntity<MembresiaResponseDTO> CrearNuevaMembresia(@Valid @RequestBody MembresiaRequestDTO dto) {
        MembresiaResponseDTO nueva = membresiaServices.CrearMembresia(dto);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    // Listar todas las membresías
    @GetMapping
    public ResponseEntity<List<MembresiaResponseDTO>> ObtenerMembresias(){
        List<MembresiaResponseDTO> lista = membresiaServices.ObtenerTodasLasMembresias();
        return ResponseEntity.ok(lista);
    }

        // Obtener una membresía por ID
    @GetMapping("/{id}")
    public ResponseEntity<MembresiaResponseDTO> obtenerMembresiaPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(membresiaServices.obtenerMembresiaPorId(id));
    }

    // Actualizar membresía
    @PutMapping("/{id}")
    public ResponseEntity<MembresiaResponseDTO> actualizarMembresia(
            @PathVariable Integer id,
            @Valid @RequestBody MembresiaRequestDTO dto) {
        return ResponseEntity.ok(membresiaServices.actualizarMembresia(id, dto));
    }

    // Eliminar membresía
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMembresia(@PathVariable Integer id) {
        membresiaServices.eliminarMembresia(id);
        return ResponseEntity.noContent().build();
    }
}

