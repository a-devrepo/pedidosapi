package br.com.nca.pedidosapi.services;

import br.com.nca.pedidosapi.dtos.request.ProdutoRequest;
import br.com.nca.pedidosapi.dtos.response.ProdutoResponse;
import br.com.nca.pedidosapi.entities.Produto;
import br.com.nca.pedidosapi.repositories.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public ProdutoResponse criar(ProdutoRequest request) {

        var produto = new Produto();

        produto.setNome(request.getNome());
        produto.setPreco(request.getPreco());

        produtoRepository.save(produto);

        return toResponse(produto);
    }

    public List<ProdutoResponse> consultar() {

        var produtos = produtoRepository.findAll();

        return produtos
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ProdutoResponse toResponse(Produto produto) {
        var response = new ProdutoResponse();
        response.setId(produto.getId());
        response.setNome(produto.getNome());
        response.setPreco(produto.getPreco());

        return response;
    }
}
