package com.uniminuto.academia_distrib.infrastructure.adapter.in;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uniminuto.academia_distrib.application.port.ProfesorRepositoryOutPort;
import com.uniminuto.academia_distrib.domain.model.Profesor;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/profesores") // URL base: http://localhost:8080/api/profesores
@RequiredArgsConstructor
public class ProfesorController {
    // Inyectamos la interfaz (puerto de entrada), no la implementación
    private final ProfesorRepositoryOutPort useCase;

    @PostMapping
    public ResponseEntity<String> registrar(@RequestBody Profesor profesor) {
        try {
            // Llamamos al caso de uso para iniciar el proceso 2PC
            useCase.guardarDistribuido(profesor);
            
            return ResponseEntity.ok("Veredicto: Profesor registrado exitosamente en los 3 nodos (academia, grupos, talento).");
        } catch (Exception e) {
            // Si el 2PC falla en cualquier nodo, capturamos el error
            return ResponseEntity.internalServerError()
                    .body("Error en la transacción distribuida: " + e.getMessage());
        }
    }
}
