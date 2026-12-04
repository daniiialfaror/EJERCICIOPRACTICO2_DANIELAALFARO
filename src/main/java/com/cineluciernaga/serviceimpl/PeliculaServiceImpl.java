/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cineluciernaga.serviceimpl;

/**
 *
 * @author dania
 */

import com.cineluciernaga.domain.Pelicula;
import com.cineluciernaga.repository.PeliculaRepository;
import com.cineluciernaga.service.PeliculaService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PeliculaServiceImpl implements PeliculaService {

    private final PeliculaRepository peliculaRepository;

    public PeliculaServiceImpl(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }

    @Override
    public List<Pelicula> listarPeliculas() {
        return peliculaRepository.findAll();
    }

    @Override
    public Pelicula buscarPorId(Long id) {
        return peliculaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "La película no existe."
                ));
    }

    @Override
    public Pelicula guardarPelicula(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    @Override
    public void desactivarPelicula(Long id) {
        Pelicula pelicula = buscarPorId(id);
        pelicula.setActiva(false);
        peliculaRepository.save(pelicula);
    }
}