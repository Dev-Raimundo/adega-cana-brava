package com.devraimundo.adega.model;

import java.math.BigDecimal;

public class ProdutoLocavel extends Produto{
    private BigDecimal precoLocacaoDiaria;

    public ProdutoLocavel() {}

    public ProdutoLocavel(String nome, String categoria, int quantidadeEstoque, int quantidadeMinima,  BigDecimal precoLocacaoDiaria) {
        super(nome,  categoria, quantidadeEstoque, quantidadeMinima);
        if (precoLocacaoDiaria == null || precoLocacaoDiaria.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O preço de locação diária não pode ser  nulo ou negativo");
        }
        this.precoLocacaoDiaria = precoLocacaoDiaria;
    }

    public void atualizarPrecoLocacaoDiaria(BigDecimal precoLocacaoDiaria) {
        if (!isAtivo()) {
            throw new IllegalStateException("Não é possivel alterar preços de um produto inativo.");
        }
        if (precoLocacaoDiaria == null || precoLocacaoDiaria.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O preço de locação diária não pode ser  nulo ou negativo");
        }
        this.precoLocacaoDiaria = precoLocacaoDiaria;
    }

    public BigDecimal getPrecoLocacaoDiaria() {
        return precoLocacaoDiaria;
    }

    @Override
    public String toString() {
        return String.format(
                "%s | Diária: R$ %6.2f",
                super.toString(),
                precoLocacaoDiaria != null ? precoLocacaoDiaria : BigDecimal.ZERO
        );
    }
}
