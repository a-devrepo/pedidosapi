package br.com.nca.pedidosapi.controllers;

import br.com.nca.pedidosapi.dtos.request.ClienteRequest;
import br.com.nca.pedidosapi.services.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/api/v1/clientes")
public class ClienteController {

    private ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping("/criar")
    public ResponseEntity<?> criarCliente(@RequestBody ClienteRequest clienteRequest) {
        var response = clienteService.criar(clienteRequest);
        return ResponseEntity.ok().body(response);
    }
}
