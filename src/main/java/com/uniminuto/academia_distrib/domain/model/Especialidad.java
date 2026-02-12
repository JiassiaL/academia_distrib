package com.uniminuto.academia_distrib.domain.model;


public class Especialidad {
    private String codigo;
    private String nombre;
    private String titulo;
    private int numAsignaturas;
    
    public Especialidad() {
    }

    public Especialidad(String codigo, String nombre, String titulo, int numAsignaturas ) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.titulo = titulo;
        this.numAsignaturas = numAsignaturas;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getNumAsignaturas() {
        return numAsignaturas;
    }

    public void setNumAsignaturas(int numAsignaturas) {
        this.numAsignaturas = numAsignaturas;
    }
    
    
    
}
