package com.example.APIRESTVehiculos.controllers;

import com.example.APIRESTVehiculos.entities.Averia;
import com.example.APIRESTVehiculos.entities.Usuario;
import com.example.APIRESTVehiculos.entities.Vehiculo;
import com.example.APIRESTVehiculos.repositories.AveriaRepository;
import com.example.APIRESTVehiculos.repositories.UsuarioRepository;
import com.example.APIRESTVehiculos.repositories.VehiculoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
public class AveriaController {

    @Autowired
    private AveriaRepository averiaRepository;

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/api/averias")
    public ResponseEntity<List<Averia>> listarAverias(){
        return ResponseEntity.ok(averiaRepository.findAll());
    }

    @GetMapping("/api/averias/{id}")
    public ResponseEntity<Averia> listarAveriaPorId(@PathVariable Long id){
        return averiaRepository.findById(id)
                .map(averia -> ResponseEntity.ok(averia))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/api/averias")
    public ResponseEntity<Averia> crearAveria(@Valid @RequestBody Averia nuevaAveria, Authentication authentication){
        String email = authentication.getName();

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (nuevaAveria.getVehiculo() == null || nuevaAveria.getVehiculo().getId() == null){
            return ResponseEntity.badRequest().build();
        }

        Optional<Vehiculo> vehiculo = vehiculoRepository.findById(nuevaAveria.getVehiculo().getId());

        if(!vehiculo.isPresent()){
            return ResponseEntity.notFound().build();
        }

        nuevaAveria.setVehiculo(vehiculo.get());
        nuevaAveria.setEstado(Averia.EstadoReparacion.PENDIENTE);
        nuevaAveria.setUsuario(usuario);

        return ResponseEntity.status(HttpStatus.CREATED).body(averiaRepository.save(nuevaAveria));
    }

    @PutMapping("/api/averias/{id}")
    public ResponseEntity<Averia> actualizarAveria(@Valid @RequestBody Averia nuevaAveria, @PathVariable Long id){
        Optional<Averia> averia = averiaRepository.findById(id);
        if (averia.isPresent()) {
            averia.get().setDescripcion(nuevaAveria.getDescripcion());
            averia.get().setEstado(nuevaAveria.getEstado());
            averiaRepository.save(averia.get());
            return ResponseEntity.ok(averia.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/api/averias/{id}")
    public ResponseEntity<Void> borrarAveriaPorId(@PathVariable Long id){
        Optional<Averia> averia = averiaRepository.findById(id);
        if (!averia.isPresent()){
            return ResponseEntity.notFound().build();
        } else {
            averiaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
    }
}
