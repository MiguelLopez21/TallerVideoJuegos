package co.edu.uniquindio.poo.videojuegosapi.repository;

import co.edu.uniquindio.poo.videojuegosapi.model.Genero;
import co.edu.uniquindio.poo.videojuegosapi.model.VideoJuego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VideoJuegoRepository extends JpaRepository<VideoJuego, Long> {

    List<VideoJuego> findByGenero(Genero genero);

    List<VideoJuego> findByTituloContainingIgnoreCase(String titulo);

    @Query("SELECT v FROM VideoJuego v WHERE v.precio BETWEEN :min AND :max")
    List<VideoJuego> buscarPorRangoPrecio(@Param("min") Double min, @Param("max") Double max);

    @Query(value = "SELECT * FROM VideoJuego ORDER BY fecha_creacion DESC LIMIT 5", nativeQuery = true)
    List<VideoJuego> obtenerUltimosCinco();
}
