package com.example.APIRESTVehiculos.repositories;

import com.example.APIRESTVehiculos.entities.Averia;
import com.example.APIRESTVehiculos.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AveriaRepository extends JpaRepository<Averia, Long> {
    public boolean existsByVehiculoIdAndEstadoNot(Long vehiculoId, Averia.EstadoReparacion estado);
    List<Averia> findByUsuario(Usuario usuario);
}
