package com.duoc.GamerHeaven.service;

import com.duoc.GamerHeaven.model.Videojuego;
import com.duoc.GamerHeaven.repository.VideojuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VideojuegoService {

    @Autowired
    private VideojuegoRepository videojuegoRepository;

    // Listar todos los videojuegos
    public List<Videojuego> listarVideojuegos() {
        return videojuegoRepository.findAll();
    }

    // Buscar videojuego por ID
    public Optional<Videojuego> buscarVideojuego(int id) {
        return videojuegoRepository.findById(id);
    }

    // Buscar videojuego por titulo
    public Optional<Videojuego> buscarVideojuegoPorTitulo(String titulo) {
        return videojuegoRepository.findByTituloIgnoreCase(titulo);
    }

    // Listar videojuegos por plataforma
    public List<Videojuego> listarVideojuegosPorPlataforma(String plataforma) {
        return videojuegoRepository.findByPlataformaIgnoreCase(plataforma);
    }

    // Agregar un nuevo videojuego
    public Videojuego agregarVideojuego(Videojuego videojuego) {
        return videojuegoRepository.save(videojuego);
    }

    // Actualizar un videojuego existente
    public Optional<Videojuego> actualizarVideojuego(int id, Videojuego videojuegoActualizado) {
        return videojuegoRepository.findById(id).map(videojuego -> {
            videojuego.setTitulo(videojuegoActualizado.getTitulo());
            videojuego.setPrecio(videojuegoActualizado.getPrecio());
            videojuego.setPlataforma(videojuegoActualizado.getPlataforma());
            videojuego.setDisponibilidad(videojuegoActualizado.isDisponibilidad());
            return videojuegoRepository.save(videojuego);
        });
    }

    // Eliminar un videojuego por ID
    public boolean eliminarVideojuego(int id) {
        if (videojuegoRepository.existsById(id)) {
            videojuegoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
