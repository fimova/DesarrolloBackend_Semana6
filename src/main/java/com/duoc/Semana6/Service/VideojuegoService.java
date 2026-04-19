package com.duoc.Semana6.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.duoc.Semana6.Model.Videojuego;
import com.duoc.Semana6.Repository.VideojuegoRepository;

@Service
public class VideojuegoService {

    @Autowired
    private VideojuegoRepository videojuegoRepository;

    //lista todos los videojuegos DISPONIBLES
    public List<Videojuego> getAllVideojuegosDisponibles() {
    return videojuegoRepository.findByIsDisponibleTrue();
    }

    //buscar videojuegos por ID
    public Optional<Videojuego> getVideojuegoById(int id) {
        return videojuegoRepository.findById(id);
    }

    //buscar videojuegos por titulo
    public List<Videojuego> getVideojuegoByTitulo(String titulo) {
    return videojuegoRepository.findByTituloContainingIgnoreCase(titulo);
    }

    //filtrar por platforma. también se podría agregar sort by titulo o precio
    public List<Videojuego> getVideojuegosByPlataforma (String plataforma) {
    return videojuegoRepository.findByPlataformaContainingIgnoreCase(plataforma);
    }

    public Videojuego addVideojuego (Videojuego videojuego){
        return videojuegoRepository.save(videojuego);
    }

    public Optional<Videojuego> updateVideojuego(int id, Videojuego videojuego) {
        if (videojuegoRepository.existsById(id)) {
            videojuego.setId(id);
            return Optional.of(videojuegoRepository.save(videojuego));
        }
        return Optional.empty();
    }

    public boolean deleteVideojuego (int id) {
        if (videojuegoRepository.existsById(id)){
            videojuegoRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
}
