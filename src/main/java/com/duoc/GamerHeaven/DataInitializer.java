package com.duoc.GamerHeaven;

import com.duoc.GamerHeaven.model.Videojuego;
import com.duoc.GamerHeaven.repository.VideojuegoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(VideojuegoRepository repository) {
        return args -> {
            // Solo inserta datos si la tabla esta vacia
            if (repository.count() == 0) {
                repository.saveAll(List.of(
                    new Videojuego(0, "The Legend of Zelda: Breath of the Wild", 59990, "Nintendo Switch", true),
                    new Videojuego(0, "God of War Ragnarok",                     49990, "PlayStation 5",   true),
                    new Videojuego(0, "Halo Infinite",                           39990, "Xbox Series X",   true),
                    new Videojuego(0, "Elden Ring",                              54990, "PC",              true),
                    new Videojuego(0, "Gran Turismo 7",                          44990, "PlayStation 5",   false),
                    new Videojuego(0, "Forza Horizon 5",                         34990, "Xbox Series X",   true),
                    new Videojuego(0, "Hollow Knight",                            9990, "PC",              true),
                    new Videojuego(0, "Pokemon Scarlet",                         49990, "Nintendo Switch", false)
                ));
                System.out.println(">>> Datos de prueba insertados correctamente.");
            } else {
                System.out.println(">>> La tabla ya contiene datos, no se insertan duplicados.");
            }
        };
    }
}
