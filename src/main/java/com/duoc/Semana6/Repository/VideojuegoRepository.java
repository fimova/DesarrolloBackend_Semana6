package com.duoc.Semana6.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.duoc.Semana6.Model.Videojuego;

@Repository
public interface VideojuegoRepository extends JpaRepository <Videojuego, Integer> {
    List<Videojuego> findByIsDisponibleTrue();
    
    List<Videojuego> findByTituloContainingIgnoreCase(String titulo);

    List<Videojuego> findByPlataformaContainingIgnoreCase(String plataforma);
}
