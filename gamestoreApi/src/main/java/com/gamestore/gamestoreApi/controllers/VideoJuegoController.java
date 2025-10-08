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

import com.gamestore.gamestoreApi.dtos.VideoJuegoRequestDTO;
import com.gamestore.gamestoreApi.dtos.VideoJuegoResponseDTO;
import com.gamestore.gamestoreApi.services.VideoJuegoServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/videojuegos")
public class VideoJuegoController {

    private final VideoJuegoServices videojuegoServices;

    public VideoJuegoController(VideoJuegoServices videojuegoServices){
        this.videojuegoServices = videojuegoServices;
    }

    // EndPoint para crear una nueva sede (POST)
    @PostMapping
    public ResponseEntity<VideoJuegoResponseDTO> CrearNuevoVideojuego(@Valid @RequestBody VideoJuegoRequestDTO videojuegoRequestDTO) {
        VideoJuegoResponseDTO nuevoVideoJuego = videojuegoServices.CrearVideoJuego(videojuegoRequestDTO);
        return new ResponseEntity<>(nuevoVideoJuego, HttpStatus.CREATED);
    }

    // EndPoint  para leer todas las sedes (GET)
    @GetMapping
    public ResponseEntity<List<VideoJuegoResponseDTO>> ObtenerVideoJuegos(){
        List<VideoJuegoResponseDTO> videojuegos = videojuegoServices.ObtenerTodosLosVideoJuego();
        return ResponseEntity.ok(videojuegos);
    }

        // Obtener videojuego por ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<VideoJuegoResponseDTO> obtenerVideoJuegoPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(videojuegoServices.ObtenerVideoJuegoPorId(id));
    }

    // Actualizar videojuego por ID (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<VideoJuegoResponseDTO> actualizarVideoJuego(
            @PathVariable Integer id,
            @Valid @RequestBody VideoJuegoRequestDTO dto) {
        return ResponseEntity.ok(videojuegoServices.ActualizarVideoJuego(id, dto));
    }

    // Eliminar videojuego por ID (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarVideoJuego(@PathVariable Integer id) {
        videojuegoServices.EliminarVideoJuego(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/hola") // ->/api/sedes/hola
    public String decirHola() {
        return "Hola desde GAMESTORE";
    }
    
}