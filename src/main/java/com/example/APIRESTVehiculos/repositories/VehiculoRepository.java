package com.example.APIRESTVehiculos.repositories;

import com.example.APIRESTVehiculos.entities.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
}
