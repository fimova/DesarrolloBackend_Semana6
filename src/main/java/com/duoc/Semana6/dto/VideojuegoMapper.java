package com.duoc.Semana6.dto;

import org.springframework.stereotype.Component;

import com.duoc.Semana6.Model.Videojuego;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class VideojuegoMapper {

    public VideojuegoDTO toDTO(Videojuego v) {
        return new VideojuegoDTO(
                v.getId(),
                v.getTitulo(),
                v.getPrecio(),
                v.getPlataforma(),
                v.isDisponible()
        );
    }

    public List<VideojuegoDTO> toDTOList(List<Videojuego> lista) {
        return lista.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}