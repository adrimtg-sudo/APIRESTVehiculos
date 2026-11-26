package com.example.APIRESTVehiculos.repositories;

import com.example.APIRESTVehiculos.entities.Averia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AveriaRepository extends JpaRepository<Averia, Long> {
    public boolean existsByVehiculoIdAndEstadoNot(Long vehiculoId, Averia.EstadoReparacion estado);
}
