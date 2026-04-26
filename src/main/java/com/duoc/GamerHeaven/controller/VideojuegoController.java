package com.duoc.GamerHeaven.controller;

import com.duoc.GamerHeaven.model.Videojuego;
import com.duoc.GamerHeaven.service.VideojuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/videojuegos")
public class VideojuegoController {

    @Autowired
    private VideojuegoService videojuegoService;

    // GET /api/videojuegos - Listar todos los videojuegos
    @GetMapping
    public ResponseEntity<List<Videojuego>> listarVideojuegos() {
        List<Videojuego> videojuegos = videojuegoService.listarVideojuegos();
        return ResponseEntity.ok(videojuegos);
    }

    // GET /api/videojuegos/{id} - Buscar videojuego por ID
    @GetMapping("/{id}")
    public ResponseEntity<Videojuego> buscarVideojuego(@PathVariable int id) {
        return videojuegoService.buscarVideojuego(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/videojuegos/titulo/{titulo} - Buscar videojuego por titulo
    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<Videojuego> buscarVideojuegoPorTitulo(@PathVariable String titulo) {
        return videojuegoService.buscarVideojuegoPorTitulo(titulo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/videojuegos/plataforma/{plataforma} - Listar videojuegos por plataforma
    @GetMapping("/plataforma/{plataforma}")
    public ResponseEntity<List<Videojuego>> listarVideojuegosPorPlataforma(@PathVariable String plataforma) {
        List<Videojuego> videojuegos = videojuegoService.listarVideojuegosPorPlataforma(plataforma);
        return ResponseEntity.ok(videojuegos);
    }

    // POST /api/videojuegos - Agregar un nuevo videojuego
    @PostMapping
    public ResponseEntity<Videojuego> agregarVideojuego(@RequestBody Videojuego videojuego) {
        Videojuego nuevo = videojuegoService.agregarVideojuego(videojuego);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    // PUT /api/videojuegos/{id} - Actualizar un videojuego existente
    @PutMapping("/{id}")
    public ResponseEntity<Videojuego> actualizarVideojuego(@PathVariable int id,
                                                            @RequestBody Videojuego videojuego) {
        return videojuegoService.actualizarVideojuego(id, videojuego)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/videojuegos/{id} - Eliminar un videojuego
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarVideojuego(@PathVariable int id) {
        if (videojuegoService.eliminarVideojuego(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
