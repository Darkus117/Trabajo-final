package com.gamestore.gamestoreApi.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gamestore.gamestoreApi.dtos.ReservaRequestDTO;
import com.gamestore.gamestoreApi.dtos.ReservaResponseDTO;
import com.gamestore.gamestoreApi.entities.Reserva;
import com.gamestore.gamestoreApi.repositories.ReservaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ReservaServices {

    private final ReservaRepository reservaRepository;

    public ReservaServices(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    // Crear nueva reserva
    public ReservaResponseDTO CrearReserva(ReservaRequestDTO dto) {
        Reserva nueva = new Reserva();
        nueva.setFecha_inicio(dto.getFecha_inicio());
        nueva.setFecha_final(dto.getFecha_final());
        nueva.setHoras_jugadas(dto.getHoras_jugadas());
        nueva.setValor_final(dto.getValor_final());

        Reserva guardada = reservaRepository.save(nueva);
        return convertir_A_DTO(guardada);
    }

    // Listar todas las reservas
    public List<ReservaResponseDTO> ObtenerTodasLasReservas() {
        return reservaRepository.findAll()
                .stream()
                .map(this::convertir_A_DTO)
                .collect(Collectors.toList());
    }

    private ReservaResponseDTO convertir_A_DTO(Reserva reserva) {
        ReservaResponseDTO dto = new ReservaResponseDTO();
        dto.setId(reserva.getId());
        dto.setFecha_inicio(reserva.getFecha_inicio());
        dto.setFecha_final(reserva.getFecha_final());
        dto.setHoras_jugadas(reserva.getHoras_jugadas());
        dto.setValor_final(reserva.getValor_final());
        return dto;
    }

        // Obtener reserva por ID
    public ReservaResponseDTO ObtenerReservaPorId(Integer id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada con id: " + id));
        return convertir_A_DTO(reserva);
    }

    // Actualizar reserva por ID
    public ReservaResponseDTO ActualizarReserva(Integer id, ReservaRequestDTO dto) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reserva no encontrada con id: " + id));

        reserva.setFecha_inicio(dto.getFecha_inicio());
        reserva.setFecha_final(dto.getFecha_final());
        reserva.setHoras_jugadas(dto.getHoras_jugadas());
        reserva.setValor_final(dto.getValor_final());

        Reserva actualizada = reservaRepository.save(reserva);
        return convertir_A_DTO(actualizada);
    }

    // Eliminar reserva por ID
    public void EliminarReserva(Integer id) {
        if (!reservaRepository.existsById(id)) {
            throw new EntityNotFoundException("Reserva no encontrada con id: " + id);
        }
        reservaRepository.deleteById(id);
    }
}
