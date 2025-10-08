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

import com.gamestore.gamestoreApi.dtos.ClienteRequestDTO;
import com.gamestore.gamestoreApi.dtos.ClienteResponseDTO;
import com.gamestore.gamestoreApi.services.ClienteServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteServices clienteServices;

    public ClienteController(ClienteServices clienteServices) {
        this.clienteServices = clienteServices;
    }

    // Crear nuevo cliente
    @PostMapping
    public ResponseEntity<ClienteResponseDTO> CrearNuevoCliente(@Valid @RequestBody ClienteRequestDTO dto) {
        ClienteResponseDTO nuevo = clienteServices.CrearCliente(dto);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    // Listar todos los clientes
    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> ObtenerClientes() {
        List<ClienteResponseDTO> lista = clienteServices.ObtenerTodosLosClientes();
        return ResponseEntity.ok(lista);
    }
        // el id en la url es una variable que puede cambiar
    @GetMapping("/{id}") 
    public ResponseEntity<ClienteResponseDTO> obtenerclientePorId(@PathVariable Integer id){
        // @PathVariable extrae el valor de id de la url
        ClienteResponseDTO cliente = clienteServices.obtenerclientePorId(id);
        return ResponseEntity.ok(cliente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> Actualizarcliente(@PathVariable Integer id, @Valid @RequestBody ClienteRequestDTO ClienteRequestDTO){
        ClienteResponseDTO clienteActualizada = clienteServices.Actualizarcliente(id, ClienteRequestDTO);
        return ResponseEntity.ok(clienteActualizada);
    }   

    //eliminar una cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarcliente(@PathVariable Integer id){
        clienteServices.Eliminarcliente(id);
        return ResponseEntity.noContent().build();
    }
}
