package br.com.nca.pedidosapi.repositories;

import br.com.nca.pedidosapi.entities.ItemPedido;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ItemPedidoRepository extends MongoRepository<ItemPedido, UUID> { }
