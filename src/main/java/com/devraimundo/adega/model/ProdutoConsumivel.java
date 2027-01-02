package com.devraimundo.adega.model;

import java.math.BigDecimal;

public class ProdutoConsumivel extends Produto{
    private BigDecimal precoCusto;
    private BigDecimal precoVenda;

    public ProdutoConsumivel() {}

    public ProdutoConsumivel(String nome, String categoria, int quantidadeEstoque, int quantidadeMinima, BigDecimal precoCusto, BigDecimal precoVenda) {
        super(nome, categoria, quantidadeEstoque, quantidadeMinima);
        if (precoCusto == null || precoCusto.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O preço de custo não pode ser nulo ou negativo");
        }
        if (precoVenda == null || precoVenda.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O preço de venda não pode ser nulo ou negativo.");
        }
        if (precoVenda.compareTo(precoCusto) < 0) {
            throw new IllegalArgumentException("O preço de venda não pode ser menor que o preço de custo.");
        }

        this.precoCusto = precoCusto;
        this.precoVenda = precoVenda;
    }

    public void atualizarPrecos(BigDecimal novoPrecoCusto,  BigDecimal novoPrecoVenda) {
        if (!isAtivo()) {
            throw new IllegalStateException("Não é possivel alterar preços de um produto inativo.");
        }
        if (novoPrecoCusto == null || novoPrecoCusto.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O preço de custo não pode ser nulo ou negativo.");
        }
        if (novoPrecoVenda == null || novoPrecoVenda.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O preço de venda não pode ser nulo ou negativo.");
        }
        if (novoPrecoVenda.compareTo(novoPrecoCusto) < 0) {
            throw new IllegalArgumentException("O preço de venda não pode ser menor que o preço de custo.");
        }
        this.precoCusto = novoPrecoCusto;
        this.precoVenda = novoPrecoVenda;
    }

    public BigDecimal getPrecoCusto() {
        return precoCusto;
    }

    public void setPrecoCusto(BigDecimal precoCusto) {
        if (precoCusto == null || precoCusto.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O preço de custo não pode ser nulo ou negativo.");
        }
        this.precoCusto = precoCusto;
    }

    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(BigDecimal precoVenda) {
        if (precoVenda == null || precoVenda.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O preço de venda não pode ser nulo ou negativo.");
        }
        this.precoVenda = precoVenda;
    }

    @Override
    public String toString() {
        return String.format(
                "%s | Custo: R$ %6.2f | Venda: R$ %6.2f",
                super.toString(),
                precoCusto != null ? precoCusto : BigDecimal.ZERO,
                precoVenda != null ? precoVenda : BigDecimal.ZERO
        );
    }
}
