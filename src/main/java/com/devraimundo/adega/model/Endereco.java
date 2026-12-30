package com.devraimundo.adega.model;

import java.util.Objects;

public class Endereco {
    private static long contador = 0;
    private Long idEndereco;
    private String rua;
    private String numero;
    private String bairro;
    private String complemento;
    private String cidade;

    public Endereco() {}

    public Endereco(String rua, String numero, String bairro, String complemento, String cidade) {
        this.idEndereco = ++contador;
        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.complemento = complemento;
        this.cidade = cidade;
    }

    public Long getIdEndereco() {
        return idEndereco;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Endereco endereco = (Endereco) o;
        return Objects.equals(getIdEndereco(), endereco.getIdEndereco());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdEndereco());
    }

    @Override
    public String toString() {
        String comp = (complemento != null && !complemento.isBlank())
                ? " (" + complemento + ")"
                : "";

        return String.format(
                "[#%03d] %s, nº %s - %s, %s%s",
                idEndereco,
                rua,
                numero,
                bairro,
                cidade,
                comp
        );
    }
}
