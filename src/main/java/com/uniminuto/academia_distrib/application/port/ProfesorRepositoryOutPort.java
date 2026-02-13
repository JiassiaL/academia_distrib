package com.uniminuto.academia_distrib.application.port;

import com.uniminuto.academia_distrib.domain.model.Profesor;

public interface ProfesorRepositoryOutPort {
    void guardarDistribuido(Profesor profesor);
}
