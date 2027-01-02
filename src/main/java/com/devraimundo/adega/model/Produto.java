package com.devraimundo.adega.model;

import java.util.Objects;

public abstract class Produto {
    private static long contador = 0;
    private Long idProduto;
    private String nome;
    private String categoria;
    private int quantidadeEstoque;
    private int quantidadeMinima;
    private boolean ativo;

    public Produto() {}

    public Produto(String nome, String categoria, int quantidadeEstoque, int quantidadeMinima) {
        if (nome == null || categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("Nome e categoria são obrigatórios.");
        }
        if (quantidadeEstoque < 0 || quantidadeMinima < 0) {
            throw new IllegalArgumentException("Estoque e quantidade mínima não podem ser negativos.");
        }
        this.idProduto = ++contador;
        this.nome = nome;
        this.categoria = categoria;
        this.quantidadeEstoque = quantidadeEstoque;
        this.quantidadeMinima = quantidadeMinima;
        this.ativo = true;
    }

    public void darBaixaEstoque(int quantidadeEstoque) {
        if (!isAtivo()) {
            throw new IllegalStateException("Produto inativo não pode ser movimentado.");
        }
        if (quantidadeEstoque <= 0) {
            throw new IllegalArgumentException("Quantidade informada deve ser maior que zero.");
        }
        if (quantidadeEstoque > this.quantidadeEstoque) {
            throw new IllegalStateException("Estoque insuficiente. Disponível: " + this.quantidadeEstoque);
        }
        this.quantidadeEstoque -= quantidadeEstoque;
    }

    public boolean isEstoqueBaixo() {
        return this.quantidadeEstoque <= this.quantidadeMinima;
    }

    public void reporEstoque(int quantidadeEstoque) {
        if (!isAtivo()) {
            throw new IllegalStateException("Não é possível repor estoque de um produto inativo. Ative-o primeiro.");
        }
        if (quantidadeEstoque <= 0) {
            throw new IllegalArgumentException("Para repor estoque a quantidade informada deve ser maior que zero.");
        }
        this.quantidadeEstoque += quantidadeEstoque;
    }

    public void ativar() {
        this.ativo = true;
    }

    public void inativar() {
        this.ativo = false;
    }

    public Long getIdProduto() {
        return idProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        this.nome = nome;
    }

    public String getCategoria() {
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("A categoria não pode ser vazia.");
        }
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public int getQuantidadeMinima() {
        return quantidadeMinima;
    }

    public void setQuantidadeMinima(int quantidadeMinima) {
        if (quantidadeMinima < 0) {
            throw new IllegalArgumentException("A quantidade informada não pode ser negativa.");
        }
        this.quantidadeMinima = quantidadeMinima;
    }

    public boolean isAtivo() {
        return ativo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Produto produto = (Produto) o;
        return Objects.equals(getIdProduto(), produto.getIdProduto());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdProduto());
    }

    @Override
    public String toString() {
        String alertaEstoque = (quantidadeEstoque <= quantidadeMinima) ? " [ESTOQUE BAIXO!]" : "";
        String status = ativo ? "ATIVO" : "INATIVO";

        return String.format(
                "[#%03d] %-22s | Cat: %-12s | Estoque: %03d (Mín: %02d)%-17s | %s",
                idProduto,
                nome,
                categoria,
                quantidadeEstoque,
                quantidadeMinima,
                alertaEstoque,
                status
        );
    }
}
