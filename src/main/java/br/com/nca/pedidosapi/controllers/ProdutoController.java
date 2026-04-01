package br.com.nca.pedidosapi.controllers;

import br.com.nca.pedidosapi.dtos.request.ProdutoRequest;
import br.com.nca.pedidosapi.services.ProdutoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/produtos")
public class ProdutoController {

    private ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping("/criar")
    public ResponseEntity<?> criar(@RequestBody ProdutoRequest request) {
        var response = produtoService.criar(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/consultar")
    public ResponseEntity<?> consultar() {
        var response = produtoService.consultar();
        return ResponseEntity.ok(response);
    }
}
