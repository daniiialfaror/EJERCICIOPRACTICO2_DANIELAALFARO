/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.cineluciernaga.service;

/**
 *
 * @author dania
 */
import com.cineluciernaga.domain.Pelicula;
import java.util.List;

public interface PeliculaService {

    List<Pelicula> listarPeliculas();

    Pelicula buscarPorId(Long id);

    Pelicula guardarPelicula(Pelicula pelicula);

    void desactivarPelicula(Long id);
}
