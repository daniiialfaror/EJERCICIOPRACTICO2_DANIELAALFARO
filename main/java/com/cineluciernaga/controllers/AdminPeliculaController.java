/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cineluciernaga.controllers;

/**
 *
 * @author dania
 */

import com.cineluciernaga.domain.Pelicula;
import com.cineluciernaga.service.PeliculaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminPeliculaController {

    private final PeliculaService peliculaService;

    public AdminPeliculaController(PeliculaService peliculaService) {
        this.peliculaService = peliculaService;
    }

    @GetMapping("/admin/peliculas")
    public String listarPeliculas(Model model) {
        model.addAttribute("peliculas", peliculaService.listarPeliculas());
        return "admin-peliculas";
    }

    @GetMapping("/admin/peliculas/nueva")
    public String nuevaPelicula(Model model) {
        model.addAttribute("pelicula", new Pelicula());
        return "form-pelicula";
    }

    @PostMapping("/admin/peliculas/guardar")
    public String guardarPelicula(
            @ModelAttribute Pelicula pelicula,
            RedirectAttributes redirectAttributes) {

        pelicula.setActiva(true);
        peliculaService.guardarPelicula(pelicula);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Película guardada correctamente."
        );

        return "redirect:/admin/peliculas";
    }

    @GetMapping("/admin/peliculas/editar/{id}")
    public String editarPelicula(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("pelicula", peliculaService.buscarPorId(id));
        return "form-pelicula";
    }

    @PostMapping("/admin/peliculas/desactivar/{id}")
    public String desactivarPelicula(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        peliculaService.desactivarPelicula(id);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Película desactivada correctamente."
        );

        return "redirect:/admin/peliculas";
    }
}