/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.cineluciernaga.service;

/**
 *
 * @author dania
 */
import com.cineluciernaga.domain.Reserva;
import java.util.List;

public interface ReservaService {

    List<Reserva> listarReservas(String email);

    void cancelarReserva(Long idReserva, String email);

    void crearReserva(Long idFuncion, Short cantidad, String email);
}
