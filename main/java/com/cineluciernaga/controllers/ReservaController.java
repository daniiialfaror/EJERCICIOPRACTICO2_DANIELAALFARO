/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cineluciernaga.controllers;

/**
 *
 * @author dania
 */
import com.cineluciernaga.service.ReservaService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping("/reservas")
    public String listarReservas(
            Model model,
            Authentication authentication) {

        String email = authentication.getName();

        model.addAttribute(
                "reservas",
                reservaService.listarReservas(email)
        );

        return "reservas";
    }

    @PostMapping("/reservas/crear/{id}")
    public String crearReserva(
            @PathVariable Long id,
            @RequestParam Short cantidad,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {
            String email = authentication.getName();

            reservaService.crearReserva(id, cantidad, email);

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    "¡Reserva realizada correctamente!"
            );

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

        }

        return "redirect:/funciones";
    }

    @PostMapping("/reservas/cancelar/{id}")
    public String cancelarReserva(
            @PathVariable Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {
            String email = authentication.getName();

            reservaService.cancelarReserva(id, email);

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    "Reserva cancelada correctamente."
            );

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    e.getMessage()
            );
        }

        return "redirect:/reservas";
    }
}