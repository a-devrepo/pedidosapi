package br.com.nca.pedidosapi.controllers;

import br.com.nca.pedidosapi.dtos.request.PedidoRequest;
import br.com.nca.pedidosapi.services.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/pedidos")
public class PedidoController {

    private PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("/criar")
    public ResponseEntity<?> criar(@RequestBody PedidoRequest request) {
        var response = pedidoService.criar(request);
        return ResponseEntity.ok(response);
    }
}
