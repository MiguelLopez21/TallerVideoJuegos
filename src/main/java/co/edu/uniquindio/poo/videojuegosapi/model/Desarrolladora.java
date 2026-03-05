package co.edu.uniquindio.poo.videojuegosapi.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

    @Entity
    @Table(name = "desarrolladoras")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class Desarrolladora {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false, unique = true)
        private String nombre;

        private String sitioWeb;

        @OneToMany(mappedBy = "desarrolladora", cascade = CascadeType.ALL)
        @JsonIgnore
        private List<VideoJuego> videoJuegos;
    }
