package com.example.APIRESTVehiculos.dto;

import java.time.LocalDateTime;


public record UsuarioPerfilDTO (
    Long id,
    String email,
    String nombre,
    String apellidos,
    LocalDateTime fechaRegistro,
    String roles
) {}
