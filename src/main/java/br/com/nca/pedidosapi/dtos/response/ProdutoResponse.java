package br.com.nca.pedidosapi.dtos.response;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class ProdutoResponse {

    private UUID id;
    private String nome;
    private Double preco;
}
