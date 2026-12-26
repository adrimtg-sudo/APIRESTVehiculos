package com.example.APIRESTVehiculos.controllers;

import com.example.APIRESTVehiculos.entities.Averia;
import com.example.APIRESTVehiculos.entities.Vehiculo;
import com.example.APIRESTVehiculos.repositories.AveriaRepository;
import com.example.APIRESTVehiculos.repositories.VehiculoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class VehiculoController {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @Autowired
    private AveriaRepository averiaRepository;

    @GetMapping("/api/vehiculos")
    public ResponseEntity<List<Vehiculo>> listarVehiculos(){
        return ResponseEntity.ok(vehiculoRepository.findAll());
    }

    @GetMapping("/api/vehiculos/{id}")
    public ResponseEntity<Vehiculo> buscarVehiculoPorId(@PathVariable Long id){
        return vehiculoRepository.findById(id)
                .map(vehiculo -> ResponseEntity.ok(vehiculo))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Valid
    @PostMapping("/api/vehiculos")
    public ResponseEntity<Vehiculo> crearVehiculo(@Valid @RequestBody Vehiculo vehiculo){
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculoRepository.save(vehiculo));
    }

    @PutMapping("/api/vehiculos/{id}")
    public ResponseEntity<Vehiculo> actualizarVehiculo(@RequestBody Vehiculo vehiculoNuevo, @PathVariable Long id){
        Optional<Vehiculo> vehiculo = vehiculoRepository.findById(id);
        if (vehiculo.isPresent()) {
            vehiculo.get().setMatricula(vehiculoNuevo.getMatricula());
            vehiculo.get().setFechaMatriculacion(vehiculoNuevo.getFechaMatriculacion());
            vehiculo.get().setModelo(vehiculoNuevo.getModelo());
            vehiculoRepository.save(vehiculo.get());
            return ResponseEntity.ok(vehiculo.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/api/vehiculos/{id}")
    public ResponseEntity<Void> borrarVehiculo(@PathVariable Long id){
        Optional<Vehiculo> vehiculo = vehiculoRepository.findById(id);
        if (!vehiculo.isPresent()){
            return ResponseEntity.notFound().build();
        }

        boolean hayAveriasPendientes = averiaRepository.existsByVehiculoIdAndEstadoNot(id, Averia.EstadoReparacion.TERMINADO);

        if (hayAveriasPendientes) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        vehiculoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/api/vehiculos/{id}/averias")
    public ResponseEntity<List<Averia>> listarAveriasPorId(@PathVariable Long id){
        Optional<Vehiculo> vehiculo = vehiculoRepository.findById(id);
        if (!vehiculo.isPresent()){
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(vehiculo.get().getAverias());
        }
    }
}
