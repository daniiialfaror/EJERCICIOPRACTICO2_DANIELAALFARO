/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cineluciernaga.controllers;

/**
 *
 * @author dania
 */
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ContactoController {

    @GetMapping("/contacto")
    public String mostrarContacto() {
        return "contacto";
    }

    @PostMapping("/contacto")
    public String enviarContacto(
            @RequestParam String nombre,
            @RequestParam String email,
            @RequestParam String mensaje,
            Model model) {

        nombre = nombre.trim();
        email = email.trim();
        mensaje = mensaje.trim();

        if (nombre.isEmpty() || email.isEmpty() || mensaje.isEmpty()) {
            model.addAttribute("error",
                    "Todos los campos son obligatorios.");

            model.addAttribute("nombre", nombre);
            model.addAttribute("email", email);
            model.addAttribute("mensaje", mensaje);

            return "contacto";
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            model.addAttribute("error",
                    "Ingrese un correo electrónico válido.");

            model.addAttribute("nombre", nombre);
            model.addAttribute("email", email);
            model.addAttribute("mensaje", mensaje);

            return "contacto";
        }

        model.addAttribute("nombre", nombre);
        model.addAttribute("confirmacion",
                "Gracias por contactarnos, " + nombre
                + ". Hemos recibido tu mensaje.");

        return "contacto";
    }
}
