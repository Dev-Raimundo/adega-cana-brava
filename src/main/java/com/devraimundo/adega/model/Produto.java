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
        this.idProduto = ++contador;
        this.nome = nome;
        this.categoria = categoria;
        this.quantidadeEstoque = quantidadeEstoque;
        this.quantidadeMinima = quantidadeMinima;
        this.ativo = true;
    }

    public Long getIdProduto() {
        return idProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public int getQuantidadeMinima() {
        return quantidadeMinima;
    }

    public void setQuantidadeMinima(int quantidadeMinima) {
        this.quantidadeMinima = quantidadeMinima;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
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
