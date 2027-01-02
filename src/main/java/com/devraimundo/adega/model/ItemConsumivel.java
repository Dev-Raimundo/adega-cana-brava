package com.devraimundo.adega.model;

import java.math.BigDecimal;

public class ItemConsumivel {
    private ProdutoConsumivel produtoConsumivel;
    private BigDecimal precoUnitario;
    private int quantidade;
    private BigDecimal subTotal;

    public ItemConsumivel() {}

    public ItemConsumivel(ProdutoConsumivel produtoConsumivel, int quantidade) {
        if (produtoConsumivel == null) {
            throw new IllegalArgumentException("O produto não pode ser nulo.");
        }
        if (!produtoConsumivel.isAtivo()) {
            throw new IllegalStateException("Não é possivel adicionar um produto inativo a venda.")
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade informada não pode ser 0 ou negativa.");
        }

        this.produtoConsumivel = produtoConsumivel;
        this.precoUnitario = produtoConsumivel.getPrecoCusto();
        this.quantidade = quantidade;
        recalcularSubTotal();
    }

    public void alterarQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade informada deve ser maior que zero.");
        }
        this.quantidade = quantidade;
        recalcularSubTotal();
    }

    private void recalcularSubTotal() {
        this.subTotal = this.precoUnitario.multiply(BigDecimal.valueOf(this.quantidade));
    }

    public ProdutoConsumivel getProduto() {
        return produtoConsumivel;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public BigDecimal getSubTotal() {
        return subTotal;
    }

    @Override
    public String toString() {
        String nomeProduto = (produtoConsumivel != null) ? produtoConsumivel.getNome() : "Item não informado";
        BigDecimal unitario = (precoUnitario != null) ? precoUnitario : BigDecimal.ZERO;
        BigDecimal total = (subTotal != null) ? subTotal : BigDecimal.ZERO;

        return String.format(
                "%02dx %-22s | Unit: R$ %6.2f | Subtotal: R$ %7.2f",
                quantidade,
                nomeProduto,
                unitario,
                total
        );
    }
}
