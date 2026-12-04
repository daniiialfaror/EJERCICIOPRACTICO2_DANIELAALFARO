/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.cineluciernaga.service;

/**
 *
 * @author dania
 */
import com.cineluciernaga.domain.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    Usuario registrarUsuario(String nombre, String email, String password);

    List<Usuario> listarUsuarios();

    Optional<Usuario> buscarPorId(Long id);

    void desactivarUsuario(Long id);

    Usuario crearUsuarioAdmin(String nombre, String email, String password, Long rolId);

    Usuario editarUsuarioAdmin(Long id, String nombre, String email, String password, Long rolId);
}