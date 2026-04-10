package com.example.demo_prova.models;

import com.example.demo_prova.enums.ProdutoEnum;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class ProdutoModel {

    @Id
    @GeneratedValue()
    private Long id;
    private String nome;
    private String descricao;
    private float preco;
    private ProdutoEnum status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public ProdutoEnum getStatus() {
        return status;
    }

    public void setStatus(ProdutoEnum status) {
        this.status = status;
    }
}
