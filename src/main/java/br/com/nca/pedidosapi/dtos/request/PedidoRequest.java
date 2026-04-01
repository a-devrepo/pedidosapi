package br.com.nca.pedidosapi.dtos.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class PedidoRequest {

    private UUID clienteId;
    private List<ItemPedidoRequest> itensPedido;
}
