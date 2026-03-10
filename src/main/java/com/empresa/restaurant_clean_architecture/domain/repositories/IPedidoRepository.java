package com.empresa.restaurant_clean_architecture.domain.repositories;

import com.empresa.restaurant_clean_architecture.domain.entities.Pedido;

public interface IPedidoRepository {
    void guardar(Pedido pedido);
}
