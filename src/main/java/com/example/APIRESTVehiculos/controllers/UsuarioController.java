package com.example.APIRESTVehiculos.controllers;

import com.example.APIRESTVehiculos.dto.AveriaDTO;
import com.example.APIRESTVehiculos.dto.UsuarioPerfilDTO;
import com.example.APIRESTVehiculos.entities.Averia;
import com.example.APIRESTVehiculos.entities.Usuario;
import com.example.APIRESTVehiculos.repositories.AveriaRepository;
import com.example.APIRESTVehiculos.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private AveriaRepository averiaRepository;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/api/usuarios")
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        return  ResponseEntity.ok(usuarioRepository.findAll());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/api/usuarios/{id}")
    public ResponseEntity<Usuario> findUsuarioById(@PathVariable long id) {
        return usuarioRepository.findById(id).
                map(usuario -> ResponseEntity.ok(usuario))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/api/perfil")
    public ResponseEntity<UsuarioPerfilDTO> obtenerPerfil(Authentication authentication) {
        String email = authentication.getName();

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        UsuarioPerfilDTO dto = new UsuarioPerfilDTO(
            usuario.getId(),
            usuario.getApellidos(),
            usuario.getNombre(),
            usuario.getEmail(),
            usuario.getFechaRegistro(),
            usuario.getRoles()
        );

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/api/perfil/averias")
    public ResponseEntity<List<AveriaDTO>> listarMisAverias(Authentication authentication){
        String email = authentication.getName();

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        List<AveriaDTO> averias = averiaRepository.findByUsuario(usuario).stream()
                .map(averia -> {
                    AveriaDTO dto = new AveriaDTO(
                        averia.getId(),
                        averia.getDescripcion(),
                        averia.getFechaCreacion(),
                        averia.getEstado()
                    );
                    return dto;
                }).toList();

        return ResponseEntity.ok(averias);
    }
}
