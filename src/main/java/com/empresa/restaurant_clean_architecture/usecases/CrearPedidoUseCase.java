package com.empresa.restaurant_clean_architecture.usecases;

import com.empresa.restaurant_clean_architecture.adapters.dtos.CrearPedidoRequest;
import com.empresa.restaurant_clean_architecture.adapters.dtos.PedidoResponse;
import com.empresa.restaurant_clean_architecture.adapters.dtos.PlatoResponse;
import com.empresa.restaurant_clean_architecture.domain.entities.Pedido;
import com.empresa.restaurant_clean_architecture.domain.entities.Plato;
import com.empresa.restaurant_clean_architecture.domain.repositories.IPedidoRepository;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service // clean architecture - se recomien estrictamente crear un archivo de configuración para cada use case pero por practicidad se omite
public class CrearPedidoUseCase {

    private final IPedidoRepository repository;

    public CrearPedidoUseCase(IPedidoRepository repository){
        this.repository = repository;
    }

    public PedidoResponse ejecutar(CrearPedidoRequest request){
        
        Pedido pedido = new Pedido();
        
        request.getPlatos().forEach(platoRequest -> {
            Plato plato = new Plato(platoRequest.getNombre(), platoRequest.getPrecio());
            pedido.agregarPlato(plato);
        });

        repository.guardar(pedido);
        
        String pedidoId = UUID.randomUUID().toString();
        
        var platosResponse = pedido.getPlatos().stream()
            .map(plato -> new PlatoResponse(plato.getNombre(), plato.getPrecio()))
            .toList();
        
        return new PedidoResponse(pedidoId, platosResponse, pedido.getTotal());
    }

}