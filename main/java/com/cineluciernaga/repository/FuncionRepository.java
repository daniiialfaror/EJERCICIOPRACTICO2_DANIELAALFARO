/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.cineluciernaga.repository;

/**
 *
 * @author dania
 */
import com.cineluciernaga.domain.Funcion;
import com.cineluciernaga.domain.EstadoReserva;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface FuncionRepository extends JpaRepository<Funcion, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT f FROM Funcion f
        WHERE f.id = :id
        AND f.activa = true
        AND f.fechaHora > :ahora
        """)
    Optional<Funcion> buscarFuncionDisponible(
            @Param("id") Long id,
            @Param("ahora") LocalDateTime ahora
    );

    @Query("""
        SELECT COALESCE(SUM(r.cantidad), 0)
        FROM Reserva r
        WHERE r.funcion.id = :funcionId
        AND r.estado = :estado
        """)
    Long contarEntradasReservadas(
            @Param("funcionId") Long funcionId,
            @Param("estado") EstadoReserva estado
    );

    @Query("""
        SELECT f FROM Funcion f
        WHERE f.activa = true
        AND f.fechaHora > :ahora
        AND f.pelicula.activa = true
        AND (:titulo IS NULL
             OR LOWER(f.pelicula.titulo)
             LIKE LOWER(CONCAT('%', :titulo, '%')))
        AND (:genero IS NULL
             OR LOWER(f.pelicula.genero)
             = LOWER(:genero))
        AND (:fechaInicio IS NULL
             OR f.fechaHora >= :fechaInicio)
        AND (:fechaFin IS NULL
             OR f.fechaHora <= :fechaFin)
        ORDER BY f.fechaHora ASC
        """)
    List<Funcion> buscarFuncionesCartelera(
            @Param("ahora") LocalDateTime ahora,
            @Param("titulo") String titulo,
            @Param("genero") String genero,
            @Param("fechaInicio") LocalDateTime fechaInicio,
            @Param("fechaFin") LocalDateTime fechaFin
    );

    @Query("""
        SELECT DISTINCT f.pelicula.genero
        FROM Funcion f
        WHERE f.activa = true
        AND f.fechaHora > :ahora
        AND f.pelicula.activa = true
        ORDER BY f.pelicula.genero
        """)
    List<String> listarGenerosCartelera(
            @Param("ahora") LocalDateTime ahora
    );
}