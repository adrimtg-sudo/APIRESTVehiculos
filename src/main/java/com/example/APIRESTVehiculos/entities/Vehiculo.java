package com.example.APIRESTVehiculos.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "vehiculos")
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String matricula;
    private String modelo;
    private LocalDate fechaMatriculacion;


    @OneToMany(mappedBy = "vehiculo", cascade = CascadeType.REMOVE)
    @JsonIgnore
    private List<Averia> averias = new ArrayList<>();
}
