/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cineluciernaga.serviceimpl;

/**
 *
 * @author dania
 */
import com.cineluciernaga.domain.EstadoReserva;
import com.cineluciernaga.domain.Funcion;
import com.cineluciernaga.domain.Reserva;
import com.cineluciernaga.domain.Usuario;
import com.cineluciernaga.repository.FuncionRepository;
import com.cineluciernaga.repository.ReservaRepository;
import com.cineluciernaga.repository.UsuarioRepository;
import com.cineluciernaga.service.ReservaService;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReservaServiceImpl implements ReservaService {

    private final ReservaRepository reservaRepository;
    private final FuncionRepository funcionRepository;
    private final UsuarioRepository usuarioRepository;

    public ReservaServiceImpl(
            ReservaRepository reservaRepository,
            FuncionRepository funcionRepository,
            UsuarioRepository usuarioRepository) {

        this.reservaRepository = reservaRepository;
        this.funcionRepository = funcionRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<Reserva> listarReservas(String email) {
        return reservaRepository.findByUsuarioEmail(email);
    }

    @Override
    @Transactional
    public void cancelarReserva(Long idReserva, String email) {

        Reserva reserva = reservaRepository
                .findByIdAndUsuarioEmail(idReserva, email)
                .orElseThrow(() -> new IllegalArgumentException(
                        "La reserva no existe o no te pertenece."
                ));

        if (reserva.getEstado() == EstadoReserva.CANCELADA) {
            throw new IllegalArgumentException(
                    "Esta reserva ya fue cancelada."
            );
        }

        if (!reserva.getFuncion().getFechaHora().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "No se puede cancelar una reserva de una función que ya comenzó."
            );
        }

        reserva.setEstado(EstadoReserva.CANCELADA);

        reservaRepository.save(reserva);
    }

    @Override
    @Transactional
    public void crearReserva(Long idFuncion, Short cantidad, String email) {

        if (cantidad == null || cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de entradas debe ser mayor que cero."
            );
        }

        Funcion funcion = funcionRepository
                .buscarFuncionDisponible(idFuncion, LocalDateTime.now())
                .orElseThrow(() -> new IllegalArgumentException(
                        "La función no existe, está inactiva o ya comenzó."
                ));

        Usuario usuario = usuarioRepository
                .findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el usuario."
                ));

        Long entradasReservadas = funcionRepository
                .contarEntradasReservadas(
                        idFuncion,
                        EstadoReserva.CONFIRMADA
                );

        if (entradasReservadas == null) {
            entradasReservadas = 0L;
        }

        long disponibles = funcion.getCapacidad() - entradasReservadas;

        if (cantidad > disponibles) {
            throw new IllegalArgumentException(
                    "No hay suficientes entradas disponibles. Entradas restantes: "
                    + Math.max(disponibles, 0)
            );
        }

        Reserva reserva = new Reserva();

        reserva.setUsuario(usuario);
        reserva.setFuncion(funcion);
        reserva.setCantidad(cantidad);
        reserva.setEstado(EstadoReserva.CONFIRMADA);
        reserva.setFechaCreacion(LocalDateTime.now());

        reservaRepository.save(reserva);
    }
}