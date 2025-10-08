package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.SedeRequestDTO;
import com.gamestore.gamestoreApi.dtos.SedeResponseDTO;
import com.gamestore.gamestoreApi.entities.Sede;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.SedeRepository;

@Service //indica la logica del negocio
public class SedeServices {
    
    private final SedeRepository sedeRepository;

    // Inyeccion de despendencias por constructor 
    public SedeServices(SedeRepository sedeRepository){
        this.sedeRepository = sedeRepository;
    }

    // metodos para crear una nueva sede
    public SedeResponseDTO CrearSede(SedeRequestDTO sedeRequestDTO){
        // 1. convertir el DTO de entrada a una entidad sede.
        Sede nuevaSede = new Sede();
        nuevaSede.setNombre_sede(sedeRequestDTO.getNombre_sede());
        nuevaSede.setDireccion(sedeRequestDTO.getDireccion());
        nuevaSede.setTelefono(sedeRequestDTO.getTelefono());

        // 2. Guardamos la entidad en la base de datos.
        Sede sedeGuardada = sedeRepository.save(nuevaSede);

        // 3. convertimos la entidad guardada en la base de datos
        return convertir_A_DTO(sedeGuardada);
    }

    // Metodo para obtener todas las sedes 
    public List<SedeResponseDTO> ObtenerTodasLasSedes(){
        // 1. Obtenemos la lista de todas las entidades sede.
        List<Sede> sedes = sedeRepository.findAll();

        // 2. Convertimos cada entidad de la lista a su DTO Correspondiente.
        return sedes.stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    // Metodo privado para reutilizar la logica de conversion
    private SedeResponseDTO convertir_A_DTO(Sede sede){
        SedeResponseDTO dto = new SedeResponseDTO();
        dto.setId(sede.getId());
        dto.setNombre_sede(sede.getNombre_sede());
        dto.setDireccion(sede.getDireccion());
        dto.setTelefono(sede.getTelefono());

        return dto;
    }
    public SedeResponseDTO obtenerSedePorId(Integer id){

        //1 buscar la sede por id. findById retorna un Optional
        Sede sede = sedeRepository.findById(id)
        //2 si no la encuentra lanza una excepcion
        .orElseThrow(()-> new ResourceNotFoundException("Sede no encontrada con id: " + id));
        //3 convertir la entidad a DTO
        return convertir_A_DTO(sede);
    }

    // Actualizar

    public SedeResponseDTO ActualizarSede(Integer id, SedeRequestDTO sedeRequestDTO){
        // 1. Primero, buscar si la sede que se quiere actualizar existe
        Sede sedeExistente = sedeRepository.findById(id)
        .orElseThrow(()->new ResourceNotFoundException("Sede no encontrada con el ID: "+id));

        // 2. si existe, actualiza sus datos con los del DTO
        sedeExistente.setNombre_sede(sedeRequestDTO.getNombre_sede());
        sedeExistente.setDireccion(sedeRequestDTO.getDireccion());
        sedeExistente.setTelefono(sedeRequestDTO.getTelefono());

        // 3. Guarda la entidad actualizada en la base de datos
        Sede sedeActualizada = sedeRepository.save(sedeExistente);

        // 4. Convierte a DTO y devuelve el resultado
        return convertir_A_DTO(sedeActualizada);
    }

    // eliminar

    public void EliminarSede(Integer id){
        // 1. verificamos que la sede exista antes de intentar borrar
        if (!sedeRepository.existsById(id)){
            throw new ResourceNotFoundException("No se puede eliminar, Sede no encontrada con el ID: "+id);
        }

        // 2. si existe la eliminamos
        sedeRepository.deleteById(id);
    }
}  

