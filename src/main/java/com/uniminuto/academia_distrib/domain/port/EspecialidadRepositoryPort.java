package com.uniminuto.academia_distrib.domain.port;

import com.uniminuto.academia_distrib.domain.model.Especialidad;

public interface EspecialidadRepositoryPort {
    Especialidad guardar(Especialidad especialidad);
    Especialidad buscarPorCodigo(String codigo);
    void eliminar(String codigo);
    
}
