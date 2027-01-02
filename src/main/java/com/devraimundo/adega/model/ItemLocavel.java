package com.devraimundo.adega.model;

import java.math.BigDecimal;

public class ItemLocavel {
    private ProdutoLocavel produtoLocavel;
    private BigDecimal precoDiaria;
    private int quantidade;
    private int quantidadeDevolvida;
    private BigDecimal subTotal;

    public ItemLocavel() {}

    public ItemLocavel(ProdutoLocavel produtoLocavel, int quantidade) {
        if (produtoLocavel == null) {
            throw new IllegalArgumentException("produtoLocavel nao pode ser nulo.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade não pode ser 0 ou negativo.");
        }

        this.produtoLocavel = produtoLocavel;
        this.quantidade = quantidade;
    }

    public void registrarDevolucaoItem(int quantidadeDevolvida) {
        if (quantidadeDevolvida >= 0 && quantidadeDevolvida <= this.quantidade) {
            this.quantidadeDevolvida = quantidadeDevolvida;
        }
    }

    public ProdutoLocavel getProdutoLocavel() {
        return produtoLocavel;
    }

    public BigDecimal getPrecoDiaria() {
        return precoDiaria;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public int getQuantidadeDevolvida() {
        return quantidadeDevolvida;
    }

    public BigDecimal getSubTotal() {
        return subTotal;
    }

    @Override
    public String toString() {
        String nomeProduto = (produtoLocavel != null) ? produtoLocavel.getNome() : "Item não informado";
        BigDecimal diaria = (precoDiaria != null) ? precoDiaria : BigDecimal.ZERO;
        BigDecimal total = (subTotal != null) ? subTotal : BigDecimal.ZERO;

        return String.format(
                "%02dx %-22s | Diária: R$ %6.2f | Devolvidos: %02d/%02d | Subtotal: R$ %7.2f",
                quantidade,
                nomeProduto,
                diaria,
                quantidadeDevolvida,
                quantidade,
                total
        );
    }
}
