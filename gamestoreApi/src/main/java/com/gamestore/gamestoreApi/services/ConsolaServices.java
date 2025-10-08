package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.ConsolaRequestDTO;
import com.gamestore.gamestoreApi.dtos.ConsolaResponseDTO;
import com.gamestore.gamestoreApi.entities.Consola;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.ConsolaRepository;

@Service
public class ConsolaServices {

    private final ConsolaRepository consolaRepository;

    public ConsolaServices(ConsolaRepository consolaRepository) {
        this.consolaRepository = consolaRepository;
    }

    // Crear nueva consola
    public ConsolaResponseDTO CrearConsola(ConsolaRequestDTO dto) {
        Consola nueva = new Consola();
        nueva.setTipo(dto.getTipo());
        nueva.setModelo(dto.getModelo());
        nueva.setEstado(dto.getEstado());

        Consola guardada = consolaRepository.save(nueva);
        return convertir_A_DTO(guardada);
    }

    // Listar todas las consolas
    public List<ConsolaResponseDTO> ObtenerTodasLasConsolas() {
        return consolaRepository.findAll()
                .stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    private ConsolaResponseDTO convertir_A_DTO(Consola consola) {
        ConsolaResponseDTO dto = new ConsolaResponseDTO();
        dto.setId(consola.getId());
        dto.setTipo(consola.getTipo());
        dto.setModelo(consola.getModelo());
        dto.setEstado(consola.getEstado());
        return dto;
    }

        public ConsolaResponseDTO obtenerconsolaPorId(Integer id){

        //1 buscar la consola por id. findById retorna un Optional
        Consola consola = consolaRepository.findById(id)
        //2 si no la encuentra lanza una excepcion
        .orElseThrow(()-> new ResourceNotFoundException("cliente no encontrada con id: " + id));
        //3 convertir la entidad a DTO
        return convertir_A_DTO(consola);
    }

        // Actualizar

    public ConsolaResponseDTO Actualizarconsola(Integer id, ConsolaRequestDTO ConsolaRequestDTO){
        // 1. Primero, buscar si la cliente que se quiere actualizar existe
        Consola consolaExistente = consolaRepository.findById(id)
        .orElseThrow(()->new ResourceNotFoundException("consola no encontrada con el ID: "+id));

        // 2. si existe, actualiza sus datos con los del DTO
        consolaExistente.setTipo(ConsolaRequestDTO.getTipo());
        consolaExistente.setModelo(ConsolaRequestDTO.getModelo());
        consolaExistente.setEstado(ConsolaRequestDTO.getEstado());


        // 3. Guarda la entidad actualizada en la base de datos
        Consola consolaActualizada = consolaRepository.save(consolaExistente);

        // 4. Convierte a DTO y devuelve el resultado
        return convertir_A_DTO(consolaActualizada);
    }

    // eliminar

    public void Eliminarconsola(Integer id){
        // 1. verificamos que la consola exista antes de intentar borrar
        if (!consolaRepository.existsById(id)){
            throw new ResourceNotFoundException("No se puede eliminar, consola no encontrada con el ID: "+id);
        }

        // 2. si existe la eliminamos
        consolaRepository.deleteById(id);
    }
}
