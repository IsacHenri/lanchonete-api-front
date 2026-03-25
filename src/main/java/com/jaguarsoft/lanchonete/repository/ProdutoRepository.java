package com.jaguarsoft.lanchonete.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jaguarsoft.lanchonete.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    // Buscar apenas produtos ativos
    List<Produto> findByAtivoTrue();

}