package com.duoc.GamerHeaven.repository;

import com.duoc.GamerHeaven.model.Videojuego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VideojuegoRepository extends JpaRepository<Videojuego, Integer> {

    // Buscar un videojuego por su titulo (busqueda exacta, ignorando mayusculas)
    Optional<Videojuego> findByTituloIgnoreCase(String titulo);

    // Listar todos los videojuegos de una plataforma especifica
    List<Videojuego> findByPlataformaIgnoreCase(String plataforma);
}
