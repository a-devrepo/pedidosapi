package br.com.nca.pedidosapi.dtos.request;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class ItemPedidoRequest {

    private UUID produtoId;
    private Integer quantidade;
}
