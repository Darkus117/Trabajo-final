package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.MembresiaRequestDTO;
import com.gamestore.gamestoreApi.dtos.MembresiaResponseDTO;
import com.gamestore.gamestoreApi.entities.Membresia;
import com.gamestore.gamestoreApi.repositories.MembresiaRepository;

@Service
public class MembresiaServices {
    
    private final MembresiaRepository membresiaRepository;

    public MembresiaServices(MembresiaRepository membresiaRepository){
        this.membresiaRepository = membresiaRepository;
    }

    // Crear nueva membresía
    public MembresiaResponseDTO CrearMembresia(MembresiaRequestDTO membresiaRequestDTO){
        Membresia nueva = new Membresia();
        nueva.setTipo(membresiaRequestDTO.getTipo());
        nueva.setDescuento(membresiaRequestDTO.getDescuento());

        Membresia guardada = membresiaRepository.save(nueva);
        return convertir_A_DTO(guardada);
    }

    // Obtener todas las membresías
    public List<MembresiaResponseDTO> ObtenerTodasLasMembresias(){
        List<Membresia> lista = membresiaRepository.findAll();
        return lista.stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    private MembresiaResponseDTO convertir_A_DTO(Membresia membresia){
        MembresiaResponseDTO dto = new MembresiaResponseDTO();
        dto.setId(membresia.getId());
        dto.setTipo(membresia.getTipo());
        dto.setDescuento(membresia.getDescuento());
        return dto;
    }

    // Obtener membresía por ID
    public MembresiaResponseDTO obtenerMembresiaPorId(Integer id){
        Membresia membresia = membresiaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Membresía no encontrada con id: " + id));
        return convertir_A_DTO(membresia);
    }       
    // Actualizar membresía
    public MembresiaResponseDTO actualizarMembresia(Integer id, MembresiaRequestDTO dto){
        Membresia existente = membresiaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Membresía no encontrada con id: " + id));
        existente.setTipo(dto.getTipo());
        existente.setDescuento(dto.getDescuento());

        Membresia actualizada = membresiaRepository.save(existente);
        return convertir_A_DTO(actualizada);
    }   
    // Eliminar membresía
    public void eliminarMembresia(Integer id){  
        if(!membresiaRepository.existsById(id)){
            throw new RuntimeException("Membresía no encontrada con id: " + id);
        }
        membresiaRepository.deleteById(id);
    }   

    
}
