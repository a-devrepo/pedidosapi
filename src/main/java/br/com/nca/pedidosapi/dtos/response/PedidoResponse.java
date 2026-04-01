package br.com.nca.pedidosapi.dtos.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
public class PedidoResponse {

    private UUID id;
    private ClienteResponse cliente;
    private LocalDateTime dataHora;
    private Double valor;
    private List<ItemPedidoResponse> itensPedido;
}
