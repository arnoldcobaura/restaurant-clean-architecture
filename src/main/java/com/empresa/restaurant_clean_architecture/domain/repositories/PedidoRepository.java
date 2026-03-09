package com.empresa.restaurant_clean_architecture.domain.repositories;

import com.empresa.restaurant_clean_architecture.domain.entities.Pedido;

public interface PedidoRepository {
    void guardar(Pedido pedido);
}
