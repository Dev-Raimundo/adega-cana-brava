package com.devraimundo.adega.model;

import java.math.BigDecimal;

public class ProdutoConsumivel extends Produto{
    private BigDecimal precoCusto;
    private BigDecimal precoVenda;

    public ProdutoConsumivel(String nome, String categoria, int quantidadeEstoque, int quantidadeMinima, BigDecimal precoCusto, BigDecimal precoVenda) {
        super(nome, categoria, quantidadeEstoque, quantidadeMinima);
        this.precoCusto = precoCusto;
        this.precoVenda = precoVenda;
    }

    public BigDecimal getPrecoCusto() {
        return precoCusto;
    }

    public void setPrecoCusto(BigDecimal precoCusto) {
        this.precoCusto = precoCusto;
    }

    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(BigDecimal precoVenda) {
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
