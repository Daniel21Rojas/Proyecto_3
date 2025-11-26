package com.gestionraciones.modelo;

public class Racion {
    private String id;
    private String nombre;
    private double calorias;
    private String categoria;
    private String descripcion;
    
    public Racion() {
    }
    
    public Racion(String id, String nombre, double calorias, String categoria, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.calorias = calorias;
        this.categoria = categoria;
        this.descripcion = descripcion;
    }
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public double getCalorias() {
        return calorias;
    }
    
    public void setCalorias(double calorias) {
        this.calorias = calorias;
    }
    
    public String getCategoria() {
        return categoria;
    }
    
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    @Override
    public String toString() {
        return "Racion{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", calorias=" + calorias +
                ", categoria='" + categoria + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}