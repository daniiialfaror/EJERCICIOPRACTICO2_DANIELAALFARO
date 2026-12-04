/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cineluciernaga.serviceimpl;

/**
 *
 * @author dania
 */
import com.cineluciernaga.domain.Rol;
import com.cineluciernaga.domain.Usuario;
import com.cineluciernaga.repository.RolRepository;
import com.cineluciernaga.repository.UsuarioRepository;
import com.cineluciernaga.service.UsuarioService;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioServiceImpl(
            UsuarioRepository usuarioRepository,
            RolRepository rolRepository,
            PasswordEncoder passwordEncoder) {

        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Usuario registrarUsuario(String nombre, String email, String password) {

        if (usuarioRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Ya existe un usuario registrado con ese correo.");
        }

        Rol rolUsuario = rolRepository.findByNombre("USUARIO")
                .orElseThrow(() -> new IllegalStateException(
                        "No se encontró el rol USUARIO en la base de datos."));

        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setEmail(email);
        usuario.setPassword(passwordEncoder.encode(password));
        usuario.setActivo(true);
        usuario.setRol(rolUsuario);

        return usuarioRepository.save(usuario);
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    @Override
    public void desactivarUsuario(Long id) {

        usuarioRepository.findById(id).ifPresent(usuario -> {
            usuario.setActivo(false);
            usuarioRepository.save(usuario);
        });
    }

    @Override
    public Usuario crearUsuarioAdmin(
            String nombre,
            String email,
            String password,
            Long rolId) {

        if (usuarioRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Ya existe un usuario registrado con ese correo.");
        }

        Rol rol = rolRepository.findById(rolId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "El rol seleccionado no existe."));

        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setEmail(email);
        usuario.setPassword(passwordEncoder.encode(password));
        usuario.setActivo(true);
        usuario.setRol(rol);

        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario editarUsuarioAdmin(
            Long id,
            String nombre,
            String email,
            String password,
            Long rolId) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "El usuario no existe."));

        Optional<Usuario> usuarioConEmail =
                usuarioRepository.findByEmail(email);

        if (usuarioConEmail.isPresent()
                && !usuarioConEmail.get().getId().equals(id)) {

            throw new IllegalArgumentException(
                    "Ese correo ya está registrado por otro usuario.");
        }

        Rol rol = rolRepository.findById(rolId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "El rol seleccionado no existe."));

        usuario.setNombre(nombre);
        usuario.setEmail(email);
        usuario.setRol(rol);

        if (password != null && !password.trim().isEmpty()) {
            usuario.setPassword(passwordEncoder.encode(password));
        }

        return usuarioRepository.save(usuario);
    }
}