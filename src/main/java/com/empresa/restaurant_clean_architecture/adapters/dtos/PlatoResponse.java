package com.empresa.restaurant_clean_architecture.adapters.dtos;

public class PlatoResponse {
    
    private String nombre;
    private double precio;

    public PlatoResponse(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
