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

import com.gamestore.gamestoreApi.dtos.ConsolaRequestDTO;
import com.gamestore.gamestoreApi.dtos.ConsolaResponseDTO;
import com.gamestore.gamestoreApi.services.ConsolaServices;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/consolas")
public class ConsolaController {

    private final ConsolaServices consolaServices;

    public ConsolaController(ConsolaServices consolaServices) {
        this.consolaServices = consolaServices;
    }

    // Crear nueva consola
    @PostMapping
    public ResponseEntity<ConsolaResponseDTO> CrearNuevaConsola(@Valid @RequestBody ConsolaRequestDTO dto) {
        ConsolaResponseDTO nueva = consolaServices.CrearConsola(dto);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    // Listar todas las consolas
    @GetMapping
    public ResponseEntity<List<ConsolaResponseDTO>> ObtenerConsolas() {
        List<ConsolaResponseDTO> lista = consolaServices.ObtenerTodasLasConsolas();
        return ResponseEntity.ok(lista);
    }
        // el id en la url es una variable que puede cambiar
    @GetMapping("/{id}") 
    public ResponseEntity<ConsolaResponseDTO> obtenerconsolaPorId(@PathVariable Integer id){
        // @PathVariable extrae el valor de id de la url
        ConsolaResponseDTO consola = consolaServices.obtenerconsolaPorId(id);
        return ResponseEntity.ok(consola);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConsolaResponseDTO> Actualizarconsola(@PathVariable Integer id, @Valid @RequestBody ConsolaRequestDTO ConsolaRequestDTO){
        ConsolaResponseDTO consolaActualizada = consolaServices.Actualizarconsola(id, ConsolaRequestDTO);
        return ResponseEntity.ok(consolaActualizada);
    }

    //eliminar una consola
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarconsola(@PathVariable Integer id){
        consolaServices.Eliminarconsola(id);
        return ResponseEntity.noContent().build();
    }
}
