package br.com.nca.pedidosapi.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Pedido {

    private UUID id;
    private LocalDateTime dataPedido;
    private String valor;
    private UUID clienteId;
}
