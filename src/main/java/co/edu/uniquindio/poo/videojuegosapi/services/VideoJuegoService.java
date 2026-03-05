package co.edu.uniquindio.poo.videojuegosapi.services;

import co.edu.uniquindio.poo.videojuegosapi.exception.ResourceNotFoundException;
import co.edu.uniquindio.poo.videojuegosapi.model.VideoJuego;
import co.edu.uniquindio.poo.videojuegosapi.repository.DesarrolladoraRepository;
import co.edu.uniquindio.poo.videojuegosapi.repository.VideoJuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoJuegoService {

    @Autowired
    private VideoJuegoRepository videoJuegoRepository;
    @Autowired
    private DesarrolladoraRepository desarrolladoraRepository;

    private void calcularIva(VideoJuego v) {
        v.setPrecioConIva(v.getPrecio() * 1.19);
    }

    public List<VideoJuego> listarTodos() {
        List<VideoJuego> juegos = videoJuegoRepository.findAll();
        juegos.forEach(this::calcularIva);
        return juegos;
    }

    public VideoJuego obtenerPorId(Long id) {
        VideoJuego v = videoJuegoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Videpjuego no encontrado con la Id: " + id));
        calcularIva(v);
        return v;
    }

    public VideoJuego guardar(VideoJuego v) {
        if (v.getPrecio() < 0 || v.getPrecio() == null) {
            throw new ResourceNotFoundException("El precio no puede ser negativo ni nulo.");
        }

        if (!desarrolladoraRepository.existsById(v.getDesarrolladora().getId())) {
            throw new ResourceNotFoundException("La desarrolladora con asignada no existe");
        }

        VideoJuego guardado = videoJuegoRepository.save(v);
        calcularIva(guardado);
        return guardado;
    }
     public VideoJuego aplicarDescuento(Long id, Double porcentaje){
        VideoJuego v = obtenerPorId(id);

        Double nuevoPrecio = v.getPrecio()-( v.getPrecio() * (porcentaje/100));
        v.setPrecio(nuevoPrecio);

        VideoJuego actualizado = videoJuegoRepository.save(v);
        calcularIva(actualizado);
        return actualizado;
     }

     public void eliminar(Long id){

        if(!videoJuegoRepository.existsById(id)){
            throw new ResourceNotFoundException("El videojuego de Id: " + id + " no se encontro: No se elimino.");
        }
        videoJuegoRepository.deleteById(id);
     }
}