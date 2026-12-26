package com.example.APIRESTVehiculos.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "averias")
public class Averia {

    public enum EstadoReparacion {
        PENDIENTE,
        EN_REPARACION,
        TERMINADO
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaUltimaActualizacion;

    @Enumerated(EnumType.STRING)
    private EstadoReparacion estado = EstadoReparacion.PENDIENTE;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Vehiculo vehiculo;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @PrePersist
    public void fechaCreacion(){
        fechaCreacion = LocalDateTime.now();
        fechaUltimaActualizacion = LocalDateTime.now();
    }

    @PreUpdate
    public void fechaActualizacion(){
        fechaUltimaActualizacion = LocalDateTime.now();
    }
}
