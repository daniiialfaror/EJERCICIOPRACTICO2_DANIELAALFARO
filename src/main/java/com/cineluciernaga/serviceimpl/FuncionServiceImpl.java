/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cineluciernaga.serviceimpl;

/**
 *
 * @author dania
 */
import com.cineluciernaga.domain.Funcion;
import com.cineluciernaga.repository.FuncionRepository;
import com.cineluciernaga.service.FuncionService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class FuncionServiceImpl implements FuncionService {

    private final FuncionRepository funcionRepository;

    public FuncionServiceImpl(FuncionRepository funcionRepository) {
        this.funcionRepository = funcionRepository;
    }

    @Override
    public List<Funcion> listarFunciones() {
        return funcionRepository.findAll();
    }

    @Override
    public Optional<Funcion> buscarPorId(Long id) {
        return funcionRepository.findById(id);
    }

    @Override
    public Funcion guardarFuncion(Funcion funcion) {
        return funcionRepository.save(funcion);
    }

    @Override
    public void desactivarFuncion(Long id) {
        funcionRepository.findById(id).ifPresent(funcion -> {
            funcion.setActiva(false);
            funcionRepository.save(funcion);
        });
    }
}

