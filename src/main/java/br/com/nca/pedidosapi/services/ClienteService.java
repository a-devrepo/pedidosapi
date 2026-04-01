package br.com.nca.pedidosapi.services;

import br.com.nca.pedidosapi.dtos.request.ClienteRequest;
import br.com.nca.pedidosapi.dtos.response.ClienteResponse;
import br.com.nca.pedidosapi.entities.Cliente;
import br.com.nca.pedidosapi.repositories.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }


    public ClienteResponse criar(ClienteRequest request) {

        var cliente = new Cliente();

        cliente.setNome(request.getNome());
        cliente.setEmail(request.getEmail());

        clienteRepository.save(cliente);

        return toResponse(cliente);
    }

    public List<ClienteResponse> consultar() {

        var clientes = clienteRepository.findAll();

        return clientes
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ClienteResponse toResponse(Cliente cliente) {
        var response = new ClienteResponse();
        response.setId(cliente.getId());
        response.setNome(cliente.getNome());
        response.setEmail(cliente.getEmail());

        return response;
    }
}
