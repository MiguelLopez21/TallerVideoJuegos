package co.edu.uniquindio.poo.videojuegosapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

    @Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class VideoJuego{
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false, length = 100)
        private String titulo;

        @Column(nullable = false)
        private Double precio;

        @Column(unique = true, nullable = false)
        private String codigoRegistro;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private Genero genero;

        @ManyToOne
        @JoinColumn(name = "desarrolladora_id")
        private Desarrolladora desarrolladora;

        //AuditoriaAutomatica
        @Column(updatable = false)
        private LocalDateTime fechaCreacion;

        private LocalDateTime fechaActualizacion;

        @PrePersist
        protected void onCreate(){
            this.fechaActualizacion = LocalDateTime.now();
        }

        @PreUpdate
        protected void onUpdate(){
            this.fechaActualizacion = LocalDateTime.now();
        }

        @Transient
        private double precioConIva;
    }
