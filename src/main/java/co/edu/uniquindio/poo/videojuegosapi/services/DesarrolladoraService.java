package co.edu.uniquindio.poo.videojuegosapi.services;

import co.edu.uniquindio.poo.videojuegosapi.model.Desarrolladora;
import co.edu.uniquindio.poo.videojuegosapi.repository.DesarrolladoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DesarrolladoraService {

    @Autowired
    private DesarrolladoraRepository repository;

    public List<Desarrolladora> listarTodas(){

        return repository.findAll();
    }

    public Desarrolladora guardar(Desarrolladora d){
        if(d.getNombre() == null || d.getNombre().isBlank()){
            throw new IllegalArgumentException("El nombre de la desarrolladora es obligatorio.");
        }
        return repository.save(d);
    }
}
