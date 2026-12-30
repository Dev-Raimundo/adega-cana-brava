package com.devraimundo.adega.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Cliente {
    private static long contador = 0;
    private Long idCliente;
    private String nome;
    private String cpf;
    private List<Endereco> enderecos = new ArrayList<>();
    private List<Telefone> telefones = new ArrayList<>();
    private BigDecimal saldoDevedor;
    private boolean bloqueado;

    public Cliente() {}

    public Cliente(String nome, String cpf) {
        this.idCliente = ++contador;
        this.nome = nome;
        this.cpf = cpf;
        this.saldoDevedor = BigDecimal.ZERO;
        this.bloqueado = false;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public List<Endereco> getEnderecos() {
        return enderecos;
    }

    public List<Telefone> getTelefones() {
        return telefones;
    }

    public BigDecimal getSaldoDevedor() {
        return saldoDevedor;
    }

    public void setSaldoDevedor(BigDecimal saldoDevedor) {
        this.saldoDevedor = saldoDevedor;
    }

    public boolean isBloqueado() {
        return bloqueado;
    }

    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(getIdCliente(), cliente.getIdCliente());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdCliente());
    }

    @Override
    public String toString() {
        BigDecimal saldo = (saldoDevedor != null) ? saldoDevedor : BigDecimal.ZERO;
        StringBuilder sb = new StringBuilder();

        sb.append("==================================================\n");
        sb.append(String.format("CLIENTE #%03d - %s\n", idCliente, nome));
        sb.append(String.format("CPF           : %s\n", cpf));
        sb.append(String.format("Status Crédito: %s\n", bloqueado ? "BLOQUEADO" : "LIBERADO"));
        sb.append(String.format("Saldo Devedor : R$ %.2f\n", saldo));
        sb.append("--------------------------------------------------\n");

        sb.append("TELEFONES:\n");
        if (telefones.isEmpty()) {
            sb.append("  (Nenhum telefone cadastrado)\n");
        } else {
            for (Telefone tel : telefones) {
                sb.append("  - ").append(tel).append("\n"); // Usa o toString() de Telefone
            }
        }

        sb.append("ENDEREÇOS:\n");
        if (enderecos.isEmpty()) {
            sb.append("  (Nenhum endereço cadastrado)\n");
        } else {
            for (Endereco end : enderecos) {
                sb.append("  - ").append(end).append("\n"); // Usa o toString() de Endereco
            }
        }

        sb.append("==================================================");
        return sb.toString();
    }
}
