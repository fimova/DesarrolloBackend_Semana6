package com.duoc.Semana6.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.duoc.Semana6.Exception.VideojuegoNotFoundException;
import com.duoc.Semana6.Model.Videojuego;
import com.duoc.Semana6.Repository.VideojuegoRepository;
import com.duoc.Semana6.dto.VideojuegoDTO;
import com.duoc.Semana6.dto.VideojuegoMapper;

@Service
public class VideojuegoService {

    @Autowired
    private VideojuegoRepository videojuegoRepository;

    @Autowired
    private VideojuegoMapper videojuegoMapper;

    //lista todos los videojuegos DISPONIBLES
    public List<VideojuegoDTO> getAllVideojuegosDisponibles() {
        List<Videojuego> lista = videojuegoRepository.findByIsDisponibleTrue();
        return videojuegoMapper.toDTOList(lista);
    }

    //buscar videojuegos por ID
    public VideojuegoDTO getVideojuegoById(int id) {
        Videojuego v = videojuegoRepository.findById(id)
            .orElseThrow(() -> new VideojuegoNotFoundException("Videojuego no encontrado con id: " + id));

        return videojuegoMapper.toDTO(v);
    }

    //buscar videojuegos por titulo
    public List<VideojuegoDTO> getVideojuegoByTitulo(String titulo) {
        return videojuegoMapper.toDTOList(
            videojuegoRepository.findByTituloContainingIgnoreCase(titulo)
        );
    }

    //filtrar por platforma. también se podría agregar sort by titulo o precio
    public List<VideojuegoDTO> getVideojuegosByPlataforma(String plataforma) {
        return videojuegoMapper.toDTOList(
            videojuegoRepository.findByPlataformaContainingIgnoreCase(plataforma)
        );
    }

    public VideojuegoDTO addVideojuego(Videojuego videojuego){
        Videojuego saved = videojuegoRepository.save(videojuego);
        return videojuegoMapper.toDTO(saved);
    }

    public VideojuegoDTO updateVideojuego(int id, Videojuego videojuego) {
        if (!videojuegoRepository.existsById(id)) {
            throw new VideojuegoNotFoundException("No existe videojuego con id: " + id);
        }

        videojuego.setId(id);
        Videojuego updated = videojuegoRepository.save(videojuego);

        return videojuegoMapper.toDTO(updated);
    }

    public void deleteVideojuego(int id) {
        if (!videojuegoRepository.existsById(id)) {
            throw new VideojuegoNotFoundException("No existe videojuego con id: " + id);
        }
        videojuegoRepository.deleteById(id);
    }
    
}
