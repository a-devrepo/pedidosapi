package br.com.nca.pedidosapi.dtos.request;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProdutoRequest {

    private String nome;
    private Double preco;
}
