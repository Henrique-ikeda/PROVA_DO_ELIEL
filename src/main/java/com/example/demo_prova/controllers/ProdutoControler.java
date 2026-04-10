package com.example.demo_prova.controllers;

import com.example.demo_prova.models.ProdutoModel;
import com.example.demo_prova.services.ProdutoServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoControler {

    @Autowired
    private ProdutoServices produtoService;

    @GetMapping
    public ResponseEntity<List<ProdutoModel>> listarProdutos(){
        List<ProdutoModel> request = produtoService.getProdutos();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoModel> getProdutoPorId(@PathVariable Long id){
        ProdutoModel request = produtoService.getProdutoPorId(id);

        if(request == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(request);
    }

    @PostMapping
    public ResponseEntity<ProdutoModel> criarProduto(@RequestBody ProdutoModel produtoModel){
        ProdutoModel request = produtoService.postProduto(produtoModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(request.getId()).toUri();
        return ResponseEntity.created(uri).body(request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id){
        boolean deletado = produtoService.deletarProduto(id);
        if(!deletado){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoModel> putProduto(@PathVariable Long id, @RequestBody ProdutoModel produtoModel){
        ProdutoModel request = produtoService.putProduto(id, produtoModel);
        if(request == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(request);
    }

}




