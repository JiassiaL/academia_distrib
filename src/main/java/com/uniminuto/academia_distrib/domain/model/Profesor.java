package com.uniminuto.academia_distrib.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Profesor {
    private Long id;
    private String nombre;
    private String especialidad;
    private boolean esTutor;
}