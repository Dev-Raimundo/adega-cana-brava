package com.devraimundo.adega.model;

import java.math.BigDecimal;

public class ItemConsumivel {
    private ProdutoConsumivel produtoConsumivel;
    private BigDecimal precoUnitario;
    private int quantidade;
    private BigDecimal subTotal;

    public ItemConsumivel() {}

    public ItemConsumivel(ProdutoConsumivel produtoConsumivel, int quantidade) {
        this.produtoConsumivel = produtoConsumivel;
        this.quantidade = quantidade;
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
