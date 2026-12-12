package com.cadastroProduto.cadastro.repository;

import com.cadastroProduto.cadastro.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
