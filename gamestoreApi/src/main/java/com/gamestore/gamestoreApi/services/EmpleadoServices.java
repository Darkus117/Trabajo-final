package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.EmpleadoRequestDTO;
import com.gamestore.gamestoreApi.dtos.EmpleadoResponseDTO;
import com.gamestore.gamestoreApi.entities.Empleado;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.EmpleadoRepository;

@Service
public class EmpleadoServices {

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoServices(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    // Crear nuevo empleado
    public EmpleadoResponseDTO CrearEmpleado(EmpleadoRequestDTO dto) {
        Empleado nuevo = new Empleado();
        nuevo.setNombre(dto.getNombre());
        nuevo.setCargo(dto.getCargo());
        

        Empleado guardado = empleadoRepository.save(nuevo);
        return convertir_A_DTO(guardado);
    }

    // Listar todos los empleados
    public List<EmpleadoResponseDTO> ObtenerTodosLosEmpleados() {
        return empleadoRepository.findAll()
                .stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    private EmpleadoResponseDTO convertir_A_DTO(Empleado empleado) {
        EmpleadoResponseDTO dto = new EmpleadoResponseDTO();
        dto.setId(empleado.getId());
        dto.setNombre(empleado.getNombre());
        dto.setCargo(empleado.getCargo());
        
        return dto;
    }

    // Buscar por ID
    public EmpleadoResponseDTO obtenerEmpleadoPorId(Integer id) {
        // 1. Buscar el empleado por id. findById retorna un Optional
        Empleado empleado = empleadoRepository.findById(id)
                // 2. Si no lo encuentra lanza una excepción
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con id: " + id));
        // 3. Convertir la entidad a DTO
        return convertir_A_DTO(empleado);
    }

    // Actualizar
    public EmpleadoResponseDTO actualizarEmpleado(Integer id, EmpleadoRequestDTO dto) {
        // 1. Primero, buscar si el empleado que se quiere actualizar existe
        Empleado empleadoExistente = empleadoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con id: " + id));

        // 2. Si existe, actualiza sus datos con los del DTO
        empleadoExistente.setNombre(dto.getNombre());
        empleadoExistente.setCargo(dto.getCargo());

        // 3. Guardar la entidad actualizada en la base de datos
        Empleado empleadoActualizado = empleadoRepository.save(empleadoExistente);

        // 4. Convertir a DTO y devolver el resultado
        return convertir_A_DTO(empleadoActualizado);
    }

    // Eliminar
    public void eliminarEmpleado(Integer id) {
        // 1. Verificar que el empleado exista antes de intentar borrar
        if (!empleadoRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se puede eliminar, empleado no encontrado con id: " + id);
        }

        // 2. Si existe lo eliminamos
        empleadoRepository.deleteById(id);
    }
}
