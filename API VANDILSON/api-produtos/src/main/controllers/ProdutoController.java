package com.apivandilson.api_produtos.controllers;

import java.util.List;

import org.hibernate.sql.Delete;
import org.springframework.web.bind.annotation.*;
import com.apivandilson.api_produtos.models.Produto;
import com.apivandilson.api_produtos.repository.ProdutoRepository;

@RequestController
@RequestMapping("/produtos")

public class ProdutoController {
    
    private final ProdutoRepository repository;

    public ProdutoController(ProdutoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Produto criar(@RequestBody Produto produto){
        return repository.save(produto);
    }

    @GetMapping
    public List<Produto> listar(){
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Produto buscar(@PathVariable Long id) {
        return repository.findById(id.osElse(null));
    }

    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable Long id, @RequestBody Produto novoProduto) {
        return repository.findByID(id).map(produto ->  {
            produto.setNome(novoProduto.getNome());
            produto.setPreco(novoProduto.getPreco());
            return repository.save(produto);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id){
        repository.deleteById(id);
    }
}
