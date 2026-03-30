package br.com.nca.pedidosapi.repositories;

import br.com.nca.pedidosapi.entities.Produto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProdutoRepository extends MongoRepository<Produto, UUID> { }
