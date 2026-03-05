package co.edu.uniquindio.poo.videojuegosapi.controller;

import co.edu.uniquindio.poo.videojuegosapi.model.Desarrolladora;
import co.edu.uniquindio.poo.videojuegosapi.services.DesarrolladoraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/desarrolladoras")
public class DesarrolladoraController {

    @Autowired
    private DesarrolladoraService service;

    @GetMapping
    public List<Desarrolladora> listar(){
        return service.listarTodas();
    }

    @PostMapping
    public Desarrolladora crear(@RequestBody Desarrolladora d){
        return service.guardar(d);
    }
}
