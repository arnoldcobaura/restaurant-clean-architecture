package com.empresa.restaurant_clean_architecture.adapters.dtos;

import java.util.List;

public class PedidoResponse {
    
    private String id;
    private List<PlatoResponse> platos;
    private double total;

    public PedidoResponse(String id, List<PlatoResponse> platos, double total) {
        this.id = id;
        this.platos = platos;
        this.total = total;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<PlatoResponse> getPlatos() {
        return platos;
    }

    public void setPlatos(List<PlatoResponse> platos) {
        this.platos = platos;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
