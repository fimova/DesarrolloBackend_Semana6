package com.duoc.Semana6.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duoc.Semana6.Model.Videojuego;
import com.duoc.Semana6.Service.VideojuegoService;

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
    public ResponseEntity<List<Videojuego>> getAllVideojuegos() {
        return ResponseEntity.ok(videojuegoService.getAllVideojuegosDisponibles());
    }

    @GetMapping("/videojuegos/{id}")
    public ResponseEntity<Videojuego> getById(@PathVariable int id) {
        return videojuegoService.getVideojuegoById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/videojuegos/titulo/{titulo}")
    public List<Videojuego> getByTitulo(@PathVariable String titulo) {
        return videojuegoService.getVideojuegoByTitulo(titulo);
    }

    @GetMapping("/videojuegos/plataforma/{plataforma}")
    public List<Videojuego> getByPlataforma(@PathVariable String plataforma) {
        return videojuegoService.getVideojuegosByPlataforma(plataforma);
    }

    @PostMapping("/videojuegos")
    public ResponseEntity<Videojuego> addVideojuego(@Valid @RequestBody Videojuego videojuego) {        
        Videojuego createdVideojuego = videojuegoService.addVideojuego(videojuego);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdVideojuego);
    }

    @PutMapping("/videojuegos/{id}")
    public ResponseEntity<Videojuego> updateVideojuego(@PathVariable int id, @Valid @RequestBody Videojuego videojuego) {
        return videojuegoService.updateVideojuego(id, videojuego)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping ("/videojuegos/{id}")
    public ResponseEntity<Void> deleteVideojuego(@PathVariable int id){
        return videojuegoService.deleteVideojuego(id)
        ? ResponseEntity.noContent().build()
        : ResponseEntity.notFound().build();
    }
    
}
