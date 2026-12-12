package com.cadastroProduto.cadastro.service;

import com.cadastroProduto.cadastro.entity.Produto;
import com.cadastroProduto.cadastro.exceptions.ProdutoNaoEncontradoException;
import com.cadastroProduto.cadastro.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

    public Produto procurarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(()-> new ProdutoNaoEncontradoException("Produto não encontrado"));
    }

    public Produto adicionar(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Produto atualizar(Long id, Produto produtoNovo) {
        Produto produtoExistente = procurarPorId(id);
        produtoExistente.setNome(produtoNovo.getNome());
        produtoExistente.setDescricao(produtoNovo.getDescricao());
        produtoExistente.setEstoque(produtoNovo.getEstoque());
        produtoExistente.setPreco(produtoNovo.getPreco());
        return produtoRepository.save(produtoExistente);
    }

    public void deletar(Long id) {
        Produto deletar = procurarPorId(id);
        produtoRepository.delete(deletar);
    }
}
