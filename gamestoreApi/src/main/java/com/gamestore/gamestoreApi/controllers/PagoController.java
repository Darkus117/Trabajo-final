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

import com.gamestore.gamestoreApi.dtos.PagoRequestDTO;
import com.gamestore.gamestoreApi.dtos.PagoResponseDTO;
import com.gamestore.gamestoreApi.services.PagoServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    private final PagoServices pagoServices;

    public PagoController(PagoServices pagoServices){
        this.pagoServices = pagoServices;
    }

    // EndPoint para crear un nuevo pago (POST)
    @PostMapping
    public ResponseEntity<PagoResponseDTO> CrearNuevoPago(@Valid @RequestBody PagoRequestDTO pagoRequestDTO) {
        PagoResponseDTO nuevoPago = pagoServices.CrearPago(pagoRequestDTO);
        return new ResponseEntity<>(nuevoPago, HttpStatus.CREATED);
    }

    // EndPoint para leer todos los pagos (GET)
    @GetMapping
    public ResponseEntity<List<PagoResponseDTO>> ObtenerPagos(){
        List<PagoResponseDTO> pagos = pagoServices.ObtenerTodosLosPagos();
        return ResponseEntity.ok(pagos);
    }

        // Obtener pago por ID
    @GetMapping("/{id}")
    public ResponseEntity<PagoResponseDTO> obtenerPagoPorId(@PathVariable Integer id){
        PagoResponseDTO pago = pagoServices.obtenerPagoPorId(id);
        return ResponseEntity.ok(pago);
    }

    // Actualizar pago
    @PutMapping("/{id}")
    public ResponseEntity<PagoResponseDTO> actualizarPago(
            @PathVariable Integer id,
            @Valid @RequestBody PagoRequestDTO dto){
        PagoResponseDTO pagoActualizado = pagoServices.actualizarPago(id, dto);
        return ResponseEntity.ok(pagoActualizado);
    }

    // Eliminar pago
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPago(@PathVariable Integer id){
        pagoServices.eliminarPago(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/ping") // -> /api/pagos/ping
    public String testPing() {
        return "Ping desde GAMESTORE - Pagos funcionando ✅";
    }
    
}
