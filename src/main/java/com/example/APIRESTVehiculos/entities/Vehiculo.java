package com.example.APIRESTVehiculos.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "vehiculos")
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La matrícula es obligatoria")
    @Pattern(regexp = "\\d{4}[A-Z]{3}]", message = "Formato de matrícula no válido")
    private String matricula;

    @NotBlank(message = "El modelo es obligatorio")
    private String modelo;

    @PastOrPresent(message = "La fecha de matriculación no puede ser posterior a la fecha actual")
    private LocalDate fechaMatriculacion;


    @OneToMany(mappedBy = "vehiculo", cascade = CascadeType.REMOVE)
    @JsonIgnore
    private List<Averia> averias = new ArrayList<>();
}
