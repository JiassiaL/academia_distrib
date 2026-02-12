package com.uniminuto.academia_distrib.domain.model;

public class Grupo {
    private String codigo;
    private int maximoEstudiantes;
    private Long idProfesor;

    public Grupo() {
    }
    
    public Grupo(String codigo, int maximoEstudiantes, Long idProfesor) {
        this.codigo = codigo;
        this.maximoEstudiantes = maximoEstudiantes;
        this.idProfesor = idProfesor;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getMaximoEstudiantes() {
        return maximoEstudiantes;
    }

    public void setMaximoEstudiantes(int maximoEstudiantes) {
        this.maximoEstudiantes = maximoEstudiantes;
    }

    public Long getIdProfesor() {
        return idProfesor;
    }

    public void setIdProfesor(Long idProfesor) {
        this.idProfesor = idProfesor;
    }
}
