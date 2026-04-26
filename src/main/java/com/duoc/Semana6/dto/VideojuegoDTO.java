package com.duoc.Semana6.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VideojuegoDTO {

    private Integer id;
    private String titulo;
    private int precio;
    private String plataforma;
    private boolean isDisponible;
}