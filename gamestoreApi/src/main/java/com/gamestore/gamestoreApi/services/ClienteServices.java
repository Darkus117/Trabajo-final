package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.ClienteRequestDTO;
import com.gamestore.gamestoreApi.dtos.ClienteResponseDTO;
import com.gamestore.gamestoreApi.entities.Cliente;
import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;
import com.gamestore.gamestoreApi.repositories.ClienteRepository;

@Service
public class ClienteServices {

    private final ClienteRepository clienteRepository;

    public ClienteServices(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // Crear nuevo cliente
    public ClienteResponseDTO CrearCliente(ClienteRequestDTO dto) {
        Cliente nuevo = new Cliente();
        nuevo.setNombre(dto.getNombre());
        nuevo.setApellido(dto.getApellido());
        nuevo.setDocumento(dto.getDocumento());
        nuevo.setCorreo(dto.getCorreo());
        nuevo.setTelefono(dto.getTelefono());

        Cliente guardado = clienteRepository.save(nuevo);
        return convertir_A_DTO(guardado);
    }

    // Listar todos los clientes
    public List<ClienteResponseDTO> ObtenerTodosLosClientes() {
        return clienteRepository.findAll()
                .stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    private ClienteResponseDTO convertir_A_DTO(Cliente cliente) {
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setApellido(cliente.getApellido());
        dto.setDocumento(cliente.getDocumento());
        dto.setCorreo(cliente.getCorreo());
        dto.setTelefono(cliente.getTelefono());
        return dto;
    }
    public ClienteResponseDTO obtenerclientePorId(Integer id){

        //1 buscar la cliente por id. findById retorna un Optional
        Cliente cliente = clienteRepository.findById(id)
        //2 si no la encuentra lanza una excepcion
        .orElseThrow(()-> new ResourceNotFoundException("cliente no encontrada con id: " + id));
        //3 convertir la entidad a DTO
        return convertir_A_DTO(cliente);
    }

    // Actualizar

    public ClienteResponseDTO Actualizarcliente(Integer id, ClienteRequestDTO ClienteRequestDTO){
        // 1. Primero, buscar si la cliente que se quiere actualizar existe
        Cliente clienteExistente = clienteRepository.findById(id)
        .orElseThrow(()->new ResourceNotFoundException("cliente no encontrada con el ID: "+id));

        // 2. si existe, actualiza sus datos con los del DTO
        clienteExistente.setNombre(ClienteRequestDTO.getNombre());
        clienteExistente.setTelefono(ClienteRequestDTO.getTelefono());
        clienteExistente.setDocumento(ClienteRequestDTO.getDocumento());
        clienteExistente.setCorreo(ClienteRequestDTO.getCorreo());
        clienteExistente.setApellido(ClienteRequestDTO.getApellido());

        // 3. Guarda la entidad actualizada en la base de datos
        Cliente clienteActualizada = clienteRepository.save(clienteExistente);

        // 4. Convierte a DTO y devuelve el resultado
        return convertir_A_DTO(clienteActualizada);
    }

    // eliminar

    public void Eliminarcliente(Integer id){
        // 1. verificamos que la cliente exista antes de intentar borrar
        if (!clienteRepository.existsById(id)){
            throw new ResourceNotFoundException("No se puede eliminar, cliente no encontrada con el ID: "+id);
        }

        // 2. si existe la eliminamos
        clienteRepository.deleteById(id);
    }
}
