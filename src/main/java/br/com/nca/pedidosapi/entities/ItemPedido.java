package br.com.nca.pedidosapi.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ItemPedido {

    private UUID id;
    private UUID pedidoId;
    private UUID produtoId;
    private Integer quantidade;
}
