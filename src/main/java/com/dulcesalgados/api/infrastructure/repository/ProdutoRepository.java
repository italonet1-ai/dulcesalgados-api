package com.dulcesalgados.api.infrastructure.repository;

import com.dulcesalgados.api.infrastructure.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {


    boolean existsByNomeProduto(String nomeProduto);
}
