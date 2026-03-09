package com.empresa.restaurant_clean_architecture.domain.entities;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private List<Plato> platos = new ArrayList<>();

    public void agregarPlato(Plato plato){
        platos.add(plato);
    }

    public List<Plato> getPlatos() {
        return platos;
    }
    
    public double getTotal() {
        return platos.stream().mapToDouble(Plato::getPrecio).sum();
    }
}
