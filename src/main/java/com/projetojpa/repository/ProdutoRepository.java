package com.projetojpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetojpa.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}

