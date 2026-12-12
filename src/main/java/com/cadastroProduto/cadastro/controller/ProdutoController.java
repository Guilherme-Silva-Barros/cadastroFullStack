package com.cadastroProduto.cadastro.controller;

import com.cadastroProduto.cadastro.entity.Produto;
import com.cadastroProduto.cadastro.repository.ProdutoRepository;
import com.cadastroProduto.cadastro.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

   private final ProdutoService produtoService;
   public  ProdutoController(ProdutoService produtoService) {
       this.produtoService = produtoService;
   }

    @GetMapping
    public List<Produto> findAll() {
        return produtoService.listar();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorID(@PathVariable Long id) {
            Produto produto = produtoService.procurarPorId(id);
            return ResponseEntity.ok(produto);
    }
    @PostMapping
    public ResponseEntity<Produto> salvar(@RequestBody Produto produto) {
            Produto produtoCriado = produtoService.adicionar(produto);
            return ResponseEntity.status(HttpStatus.CREATED).body(produto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @RequestBody Produto produto) {
            Produto atualizado = produtoService.atualizar(id, produto);
            return ResponseEntity.ok(atualizado);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<Produto>atualizarParcial(@PathVariable Long id, @RequestBody Produto produto) {
       Produto atualizado = produtoService.atualizar(id, produto);
       return ResponseEntity.ok(atualizado);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
       produtoService.deletar(id);
       return ResponseEntity.noContent().build();
    }
}
