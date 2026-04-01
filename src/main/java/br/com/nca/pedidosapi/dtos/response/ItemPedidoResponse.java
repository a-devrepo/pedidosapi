package br.com.nca.pedidosapi.dtos.response;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class ItemPedidoResponse {

    private UUID id;
    private ProdutoResponse produto;
    private Integer quantidade;
}
