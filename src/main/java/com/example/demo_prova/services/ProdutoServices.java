package com.example.demo_prova.services;

import com.example.demo_prova.models.ProdutoModel;
import com.example.demo_prova.repositorys.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoServices {
    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoModel postProduto(ProdutoModel produtoModel) {
        return produtoRepository.save(produtoModel);
    }

    public ProdutoModel getProdutoPorId(Long id){
        return produtoRepository.findById(id).orElse(null);
    }

    public List<ProdutoModel> getProdutos(){
        return produtoRepository.findAll();
    }

    public boolean deletarProduto(Long id) {
        ProdutoModel produto = produtoRepository.findById(id).orElse(null);

        if(produto == null){
            return false;
        }

        produtoRepository.deleteById(id);
        return true;
    }

    public ProdutoModel putProduto(Long id, ProdutoModel produtoModel){
        ProdutoModel produto = produtoRepository.findById(id).orElse(null);
        if(produto == null){
            return null;
        }
        produto.setNome(produtoModel.getNome());
        produto.setDescricao(produtoModel.getDescricao());
        produto.setPreco(produtoModel.getPreco());
        produto.setStatus(produtoModel.getStatus());
        return produtoRepository.save(produto);
    }
}






