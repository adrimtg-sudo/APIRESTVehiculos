package com.example.APIRESTVehiculos.dto;

import com.example.APIRESTVehiculos.entities.Averia;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

public record AveriaDTO (
    long id,
    String descripcion,
    LocalDateTime fecha,
    Averia.EstadoReparacion estado
)
{}
