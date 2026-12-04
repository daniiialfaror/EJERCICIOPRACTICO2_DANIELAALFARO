/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.cineluciernaga.service;

/**
 *
 * @author dania
 */
import com.cineluciernaga.domain.Funcion;
import java.util.List;
import java.util.Optional;

public interface FuncionService {

    List<Funcion> listarFunciones();

    Optional<Funcion> buscarPorId(Long id);

    Funcion guardarFuncion(Funcion funcion);

    void desactivarFuncion(Long id);
}
