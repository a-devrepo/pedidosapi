package br.com.nca.pedidosapi.services;

import br.com.nca.pedidosapi.dtos.request.ItemPedidoRequest;
import br.com.nca.pedidosapi.dtos.request.PedidoRequest;
import br.com.nca.pedidosapi.dtos.response.ClienteResponse;
import br.com.nca.pedidosapi.dtos.response.ItemPedidoResponse;
import br.com.nca.pedidosapi.dtos.response.PedidoResponse;
import br.com.nca.pedidosapi.dtos.response.ProdutoResponse;
import br.com.nca.pedidosapi.entities.Cliente;
import br.com.nca.pedidosapi.entities.ItemPedido;
import br.com.nca.pedidosapi.entities.Pedido;
import br.com.nca.pedidosapi.entities.Produto;
import br.com.nca.pedidosapi.repositories.ClienteRepository;
import br.com.nca.pedidosapi.repositories.ItemPedidoRepository;
import br.com.nca.pedidosapi.repositories.PedidoRepository;
import br.com.nca.pedidosapi.repositories.ProdutoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PedidoService {

    private final ItemPedidoRepository itemPedidoRepository;
    private ClienteRepository clienteRepository;
    private ProdutoRepository produtoRepository;
    private PedidoRepository pedidoRepository;
    private RabbitTemplate rabbitTemplate;
    private ObjectMapper objectMapper;
    private Queue queue;

    public PedidoService(ClienteRepository clienteRepository, ProdutoRepository produtoRepository,
                         PedidoRepository pedidoRepository, ItemPedidoRepository itemPedidoRepository,
                         RabbitTemplate rabbitTemplate, ObjectMapper objectMapper, Queue queue) {
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
        this.pedidoRepository = pedidoRepository;
        this.itemPedidoRepository = itemPedidoRepository;
        this.objectMapper = objectMapper;
        this.rabbitTemplate = rabbitTemplate;
        this.queue = queue;
    }

    public PedidoResponse criar(PedidoRequest request) {

        var cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado."));

        var pedido = criarPedido(request);

        pedidoRepository.save(pedido);

        var listaItens = converterParaListaItensPedido(request, pedido);

        itemPedidoRepository.saveAll(listaItens);

        var pedidoResponse = converterParaPedidoResponse(pedido, cliente);

        pedidoResponse.setItensPedido(converterParaListaItensPedidoResponse(listaItens));

        enviarMensagemParaFila(pedidoResponse);

        return pedidoResponse;
    }

    private void enviarMensagemParaFila(PedidoResponse pedidoResponse) {
        try {
            var objetoJson = objectMapper.writeValueAsString(pedidoResponse);
            rabbitTemplate.convertAndSend(queue.getName(), objetoJson);
        } catch (Exception e) {
            throw new IllegalArgumentException("Falha ao enviar para mensageria: " + e.getMessage());
        }
    }

    private Pedido criarPedido(PedidoRequest request) {

        var pedido = new Pedido();

        pedido.setClienteId(request.getClienteId());
        pedido.setDataPedido(LocalDateTime.now());
        pedido.setValor(calcularValorTotal(request.getItensPedido()));

        return pedido;
    }

    private PedidoResponse converterParaPedidoResponse(Pedido pedido, Cliente cliente) {

        var pedidoResponse = new PedidoResponse();
        pedidoResponse.setId(pedido.getId());
        pedidoResponse.setDataHora(pedido.getDataPedido());
        pedidoResponse.setValor(pedido.getValor());

        pedidoResponse.setCliente(new ClienteResponse());
        pedidoResponse.getCliente().setId(cliente.getId());
        pedidoResponse.getCliente().setNome(cliente.getNome());
        pedidoResponse.getCliente().setEmail(cliente.getEmail());

        return pedidoResponse;
    }

    private List<ItemPedido> converterParaListaItensPedido(PedidoRequest request, Pedido pedido) {

        var itensPedido = new ArrayList<ItemPedido>();

        for (var item : request.getItensPedido()) {
            var produto = produtoRepository.findById(item.getProdutoId())
                    .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado."));

            var itemPedido = new ItemPedido();
            itemPedido.setPedidoId(pedido.getId());
            itemPedido.setProdutoId(produto.getId());
            itemPedido.setQuantidade(item.getQuantidade());
            itensPedido.add(itemPedido);
        }

        return itensPedido;
    }

    private List<ItemPedidoResponse> converterParaListaItensPedidoResponse(List<ItemPedido> itensPedido) {
        var itensResponse = new ArrayList<ItemPedidoResponse>();

        for (var item : itensPedido) {

            var itemPedidoResponse = new ItemPedidoResponse();
            itemPedidoResponse.setId(item.getProdutoId());
            itemPedidoResponse.setQuantidade(item.getQuantidade());
            itemPedidoResponse.setProduto(new ProdutoResponse());

            var produto = buscarProdutoPorId(item.getProdutoId());
            itemPedidoResponse.getProduto().setId(produto.getId());
            itemPedidoResponse.getProduto().setNome(produto.getNome());
            itemPedidoResponse.getProduto().setPreco(produto.getPreco());
            itensResponse.add(itemPedidoResponse);
        }
        return itensResponse;
    }

    private Double calcularValorTotal(List<ItemPedidoRequest> itensPedido) {

        var valorTotal = 0.0;

        for (var item : itensPedido) {
            var precoProduto = buscarProdutoPorId(item.getProdutoId()).getPreco();
            var totalItem = item.getQuantidade() * precoProduto;
            valorTotal += totalItem;
        }
        return valorTotal;
    }

    private Produto buscarProdutoPorId(UUID id) {
        return produtoRepository.findById(id).get();
    }
}
