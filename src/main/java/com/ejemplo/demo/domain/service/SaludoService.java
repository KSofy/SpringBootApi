package com.ejemplo.demo.domain.service;

import com.ejemplo.demo.api.dto.SaludoResponse;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class SaludoService {

    public SaludoResponse crearSaludo(String nombre) {
        String nombreNormalizado = normalizarNombre(nombre);
        String mensaje = "Hola, %s. Bienvenido a Spring Boot 3!".formatted(nombreNormalizado);
        return new SaludoResponse(mensaje, Instant.now());
    }

    /*
    PASO 4 (EJERCICIO):
    - Modifica esta logica para personalizar el formato del nombre.
    - Ideas:
      1) Primera letra mayuscula y resto minuscula.
      2) Rechazar nombres con numeros.
      3) Agregar prefijo "Estudiante".
    */
    String normalizarNombre(String nombre) {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }

        String limpio = nombre.trim();

        // Validar que no tenga números
        if (limpio.matches(".*\\d.*")) {
            throw new IllegalArgumentException("El nombre no puede contener números");
        }

        // Capitalizar
        String nombreCapitalizado;
        if (limpio.length() < 2) {
            nombreCapitalizado = limpio.toUpperCase();
        } else {
            nombreCapitalizado = limpio.substring(0,1).toUpperCase() + 
                                 limpio.substring(1).toLowerCase();
        }

        // AGREGAR PREFIJO "Estudiante" 
        return "Estudiante " + nombreCapitalizado;
}
}
