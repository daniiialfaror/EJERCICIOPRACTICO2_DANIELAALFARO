/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cineluciernaga.controllers;

/**
 *
 * @author dania
 */
import com.cineluciernaga.domain.Funcion;
import com.cineluciernaga.repository.PeliculaRepository;
import com.cineluciernaga.repository.FuncionRepository;
import com.cineluciernaga.service.FuncionService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FuncionController {

    private final FuncionService funcionService;
    private final PeliculaRepository peliculaRepository;
    private final FuncionRepository funcionRepository;

    public FuncionController(
            FuncionService funcionService,
            PeliculaRepository peliculaRepository,
            FuncionRepository funcionRepository) {

        this.funcionService = funcionService;
        this.peliculaRepository = peliculaRepository;
        this.funcionRepository = funcionRepository;
    }

    @GetMapping("/funciones")
    public String listarFunciones(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String genero,
            @RequestParam(required = false) String fechaInicio,
            @RequestParam(required = false) String fechaFin,
            Model model) {

        LocalDateTime ahora = LocalDateTime.now();

        String tituloFiltro = limpiarFiltro(titulo);
        String generoFiltro = limpiarFiltro(genero);

        LocalDateTime inicio = null;
        LocalDateTime fin = null;

        if (fechaInicio != null && !fechaInicio.isBlank()) {
            inicio = LocalDate.parse(fechaInicio).atStartOfDay();
        }

        if (fechaFin != null && !fechaFin.isBlank()) {
            fin = LocalDate.parse(fechaFin).atTime(LocalTime.MAX);
        }

        model.addAttribute(
                "funciones",
                funcionRepository.buscarFuncionesCartelera(
                        ahora,
                        tituloFiltro,
                        generoFiltro,
                        inicio,
                        fin
                )
        );

        model.addAttribute(
                "generos",
                funcionRepository.listarGenerosCartelera(ahora)
        );

        model.addAttribute("tituloFiltro", titulo);
        model.addAttribute("generoFiltro", genero);
        model.addAttribute("fechaInicioFiltro", fechaInicio);
        model.addAttribute("fechaFinFiltro", fechaFin);

        return "funciones";
    }

    private String limpiarFiltro(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }

        return valor.trim();
    }

    @GetMapping("/admin/funciones")
    public String administrarFunciones(Model model) {
        model.addAttribute("funciones", funcionService.listarFunciones());
        return "admin-funciones";
    }

    @GetMapping("/admin/funciones/nueva")
    public String nuevaFuncion(Model model) {
        Funcion funcion = new Funcion();
        funcion.setActiva(true);

        model.addAttribute("funcion", funcion);
        model.addAttribute("peliculas", peliculaRepository.findAll());

        return "form-funcion";
    }

    @GetMapping("/admin/funciones/editar/{id}")
    public String editarFuncion(@PathVariable Long id, Model model) {
        Funcion funcion = funcionService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Función no encontrada"));

        model.addAttribute("funcion", funcion);
        model.addAttribute("peliculas", peliculaRepository.findAll());

        return "form-funcion";
    }

    @PostMapping("/admin/funciones/guardar")
    public String guardarFuncion(
            @ModelAttribute Funcion funcion,
            @RequestParam Long peliculaId) {

        var pelicula = peliculaRepository.findById(peliculaId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Película no encontrada"));

        funcion.setPelicula(pelicula);

        if (funcion.getId() != null) {
            Funcion existente = funcionService.buscarPorId(funcion.getId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Función no encontrada"));

            funcion.setActiva(existente.isActiva());
        } else {
            funcion.setActiva(true);
        }

        funcionService.guardarFuncion(funcion);

        return "redirect:/admin/funciones";
    }

    @PostMapping("/admin/funciones/desactivar/{id}")
    public String desactivarFuncion(@PathVariable Long id) {
        funcionService.desactivarFuncion(id);
        return "redirect:/admin/funciones";
    }
}