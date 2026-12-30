package com.devraimundo.adega.model;

import java.util.Objects;

public class Telefone {
    private static long contador = 0;
    private Long idTelefone;
    private String numero;

    public Telefone() {}

    public Telefone(String numero) {
        this.idTelefone = ++contador;
        this.numero = numero;
    }

    public Long getIdTelefone() {
        return idTelefone;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Telefone telefone = (Telefone) o;
        return Objects.equals(getIdTelefone(), telefone.getIdTelefone());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdTelefone());
    }

    @Override
    public String toString() {
        return String.format(
                "[#%03d] %s",
                idTelefone,
                (numero != null && !numero.isBlank()) ? numero : "Não informado"
        );
    }
}
