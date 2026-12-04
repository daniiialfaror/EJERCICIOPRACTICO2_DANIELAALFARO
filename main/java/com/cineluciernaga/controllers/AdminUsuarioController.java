/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cineluciernaga.controllers;

/**
 *
 * @author dania
 */
import com.cineluciernaga.domain.Usuario;
import com.cineluciernaga.repository.RolRepository;
import com.cineluciernaga.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminUsuarioController {

    private final UsuarioService usuarioService;
    private final RolRepository rolRepository;

    public AdminUsuarioController(
            UsuarioService usuarioService,
            RolRepository rolRepository) {

        this.usuarioService = usuarioService;
        this.rolRepository = rolRepository;
    }

    // Listar usuarios
    @GetMapping("/admin/usuarios")
    public String listarUsuarios(Model model) {

        model.addAttribute(
                "usuarios",
                usuarioService.listarUsuarios()
        );

        return "admin-usuarios";
    }

    // Mostrar formulario para crear usuario
    @GetMapping("/admin/usuarios/nuevo")
    public String nuevoUsuario(Model model) {

        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", rolRepository.findAll());
        model.addAttribute("titulo", "Crear usuario");

        return "form-usuario";
    }

    // Mostrar formulario para editar usuario
    @GetMapping("/admin/usuarios/editar/{id}")
    public String editarUsuario(
            @PathVariable Long id,
            Model model) {

        Usuario usuario = usuarioService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Usuario no encontrado"
                ));

        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", rolRepository.findAll());
        model.addAttribute("titulo", "Editar usuario");

        return "form-usuario";
    }

    // Guardar usuario nuevo o editar usuario existente
    @PostMapping("/admin/usuarios/guardar")
    public String guardarUsuario(
            @RequestParam(required = false) Long id,
            @RequestParam String nombre,
            @RequestParam String email,
            @RequestParam(required = false) String password,
            @RequestParam Long rolId,
            RedirectAttributes redirectAttributes) {

        if (id == null) {

            usuarioService.crearUsuarioAdmin(
                    nombre,
                    email,
                    password,
                    rolId
            );

        } else {

            usuarioService.editarUsuarioAdmin(
                    id,
                    nombre,
                    email,
                    password,
                    rolId
            );
        }

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Usuario guardado correctamente"
        );

        return "redirect:/admin/usuarios";
    }

    // Desactivar usuario
    @PostMapping("/admin/usuarios/desactivar/{id}")
    public String desactivarUsuario(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        usuarioService.desactivarUsuario(id);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Usuario desactivado correctamente"
        );

        return "redirect:/admin/usuarios";
    }
}
