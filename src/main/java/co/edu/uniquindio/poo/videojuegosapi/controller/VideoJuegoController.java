package co.edu.uniquindio.poo.videojuegosapi.controller;

import co.edu.uniquindio.poo.videojuegosapi.model.VideoJuego;
import co.edu.uniquindio.poo.videojuegosapi.services.VideoJuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videoJuegos")
public class VideoJuegoController {

    @Autowired
    private VideoJuegoService service;

    @GetMapping
    public List<VideoJuego> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public VideoJuego obtener(@PathVariable Long id){
        return service.obtenerPorId(id);
    }

    @PostMapping
    public VideoJuego crear(@RequestBody VideoJuego v){
        return service.guardar(v);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }

    @PatchMapping("/{id}/descuento")
    public VideoJuego aplicarDescuento(@PathVariable Long id, @RequestParam Double porcentaje){
        return service.aplicarDescuento(id, porcentaje);
    }

}
