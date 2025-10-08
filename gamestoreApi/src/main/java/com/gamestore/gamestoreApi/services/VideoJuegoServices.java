package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.VideoJuegoRequestDTO;
import com.gamestore.gamestoreApi.dtos.VideoJuegoResponseDTO;
import com.gamestore.gamestoreApi.entities.VideoJuego;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.VideoJuegoRepository;

@Service //indica la logica del negocio
public class VideoJuegoServices {
    
    private final VideoJuegoRepository videojuegoRepository;

    // Inyeccion de despendencias por constructor 
    public VideoJuegoServices(VideoJuegoRepository videojuegoRepository){
        this.videojuegoRepository = videojuegoRepository;
    }

    // metodos para crear una nueva sede
    public VideoJuegoResponseDTO CrearVideoJuego(VideoJuegoRequestDTO videojuegoRequestDTO){
        // 1. convertir el DTO de entrada a una entidad sede.
        VideoJuego nuevoVideoJuego = new VideoJuego();
        nuevoVideoJuego.setTitulo(videojuegoRequestDTO.getTitulo());
        nuevoVideoJuego.setCategoria(videojuegoRequestDTO.getCategoria());
        nuevoVideoJuego.setValorHora(videojuegoRequestDTO.getValorHora());

        // 2. Guardamos la entidad en la base de datos.
        VideoJuego videojuegoGuardada = videojuegoRepository.save(nuevoVideoJuego);

        // 3. convertimos la entidad guardada en la base de datos
        return convertir_A_DTO(videojuegoGuardada);
    }

    // Metodo para obtener todas las sedes 
    public List<VideoJuegoResponseDTO> ObtenerTodosLosVideoJuego(){
        // 1. Obtenemos la lista de todas las entidades sede.
        List<VideoJuego> videojuego = videojuegoRepository.findAll();

        // 2. Convertimos cada entidad de la lista a su DTO Correspondiente.
        return videojuego.stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

        // Buscar videojuego por ID
    public VideoJuegoResponseDTO ObtenerVideoJuegoPorId(Integer id) {
        VideoJuego videojuego = videojuegoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Videojuego no encontrado con id: " + id));
        return convertir_A_DTO(videojuego);
    }

    // Actualizar videojuego
    public VideoJuegoResponseDTO ActualizarVideoJuego(Integer id, VideoJuegoRequestDTO dto) {
        VideoJuego existente = videojuegoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Videojuego no encontrado con id: " + id));

        existente.setTitulo(dto.getTitulo());
        existente.setCategoria(dto.getCategoria());
        existente.setValorHora(dto.getValorHora());

        VideoJuego actualizado = videojuegoRepository.save(existente);
        return convertir_A_DTO(actualizado);
    }

    // Eliminar videojuego
    public void EliminarVideoJuego(Integer id) {
        if (!videojuegoRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se puede eliminar, videojuego no encontrado con id: " + id);
        }
        videojuegoRepository.deleteById(id);
    }

    // Metodo privado para reutilizar la logica de conversion
    private VideoJuegoResponseDTO convertir_A_DTO(VideoJuego videojuego){
        VideoJuegoResponseDTO dto = new VideoJuegoResponseDTO();
        dto.setId(videojuego.getId());
        dto.setTitulo(videojuego.getTitulo());
        dto.setCategoria(videojuego.getCategoria());
        dto.setValorHora(videojuego.getValorHora());

        return dto;
    }
}
