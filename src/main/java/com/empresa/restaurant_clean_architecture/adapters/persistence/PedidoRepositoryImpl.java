package com.empresa.restaurant_clean_architecture.adapters.persistence;

import com.empresa.restaurant_clean_architecture.domain.entities.Pedido;
import com.empresa.restaurant_clean_architecture.domain.repositories.PedidoRepository;
import org.springframework.stereotype.Repository;

@Repository
public class PedidoRepositoryImpl implements PedidoRepository {

    @Override
    public void guardar(Pedido pedido) {

        System.out.println("Guardando pedido");

    }

}