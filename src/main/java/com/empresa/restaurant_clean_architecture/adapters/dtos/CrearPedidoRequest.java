package com.empresa.restaurant_clean_architecture.adapters.dtos;

import java.util.List;

public class CrearPedidoRequest {
    
    private List<PlatoRequest> platos;

    public CrearPedidoRequest(List<PlatoRequest> platos) {
        this.platos = platos;
    }

    public List<PlatoRequest> getPlatos() {
        return platos;
    }

    public void setPlatos(List<PlatoRequest> platos) {
        this.platos = platos;
    }
}
