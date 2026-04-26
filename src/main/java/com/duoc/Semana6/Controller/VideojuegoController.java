package com.duoc.Semana6.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duoc.Semana6.Model.Videojuego;
import com.duoc.Semana6.Service.VideojuegoService;
import com.duoc.Semana6.dto.ApiResponse;
import com.duoc.Semana6.dto.VideojuegoDTO;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping ("/api")
public class VideojuegoController {

    @Autowired
    VideojuegoService videojuegoService;

    @GetMapping("/videojuegos")
    public ResponseEntity<ApiResponse<List<VideojuegoDTO>>> getAllVideojuegos() {

        List<VideojuegoDTO> lista = videojuegoService.getAllVideojuegosDisponibles();

        ApiResponse<List<VideojuegoDTO>> response =
                new ApiResponse<>(200, "Lista de videojuegos disponibles", lista, LocalDate.now());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/videojuegos/{id}")
    public ResponseEntity<ApiResponse<VideojuegoDTO>> getById(@PathVariable int id) {

        VideojuegoDTO dto = videojuegoService.getVideojuegoById(id);

        ApiResponse<VideojuegoDTO> response =
                new ApiResponse<>(200, "Videojuego encontrado", dto, LocalDate.now());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/videojuegos/titulo/{titulo}")
    public ResponseEntity<ApiResponse<List<VideojuegoDTO>>> getByTitulo(@PathVariable String titulo) {

        List<VideojuegoDTO> lista = videojuegoService.getVideojuegoByTitulo(titulo);

        String mensaje = lista.isEmpty()
        ? "No se encontraron resultados"
        : "Resultados encontrados";

        ApiResponse<List<VideojuegoDTO>> response =
                new ApiResponse<>(200, mensaje, lista, LocalDate.now());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/videojuegos/plataforma/{plataforma}")
    public ResponseEntity<ApiResponse<List<VideojuegoDTO>>> getByPlataforma(@PathVariable String plataforma) {

        List<VideojuegoDTO> lista = videojuegoService.getVideojuegosByPlataforma(plataforma);

        String mensaje = lista.isEmpty()
        ? "No se encontraron resultados"
        : "Resultados encontrados";

        ApiResponse<List<VideojuegoDTO>> response =
                new ApiResponse<>(200, mensaje, lista, LocalDate.now());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/videojuegos")
    public ResponseEntity<ApiResponse<VideojuegoDTO>> addVideojuego(@Valid @RequestBody Videojuego videojuego) {

        VideojuegoDTO created = videojuegoService.addVideojuego(videojuego);

        ApiResponse<VideojuegoDTO> response =
                new ApiResponse<>(201, "Videojuego creado correctamente", created, LocalDate.now());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/videojuegos/{id}")
    public ResponseEntity<ApiResponse<VideojuegoDTO>> updateVideojuego(@PathVariable int id, @Valid @RequestBody Videojuego videojuego) {

        VideojuegoDTO updated = videojuegoService.updateVideojuego(id, videojuego);

        ApiResponse<VideojuegoDTO> response =
                new ApiResponse<>(200, "Videojuego actualizado", updated, LocalDate.now());

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/videojuegos/{id}")
    public ResponseEntity<Void> deleteVideojuego(@PathVariable int id){
        videojuegoService.deleteVideojuego(id);
        return ResponseEntity.noContent().build();
    }
    
}
