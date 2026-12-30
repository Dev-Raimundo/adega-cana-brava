package com.devraimundo.adega.model;

import java.math.BigDecimal;

public class ProdutoLocavel extends Produto{
    private BigDecimal precoLocacaoDiaria;

    public BigDecimal getPrecoLocacaoDiaria() {
        return precoLocacaoDiaria;
    }

    public void setPrecoLocacaoDiaria(BigDecimal precoLocacaoDiaria) {
        this.precoLocacaoDiaria = precoLocacaoDiaria;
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
