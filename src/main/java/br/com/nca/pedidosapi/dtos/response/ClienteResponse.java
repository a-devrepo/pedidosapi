package br.com.nca.pedidosapi.dtos.response;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class ClienteResponse {

    private UUID id;
    private String nome;
    private String email;
}
