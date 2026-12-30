package com.devraimundo.adega.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Cliente {
    private static long contador = 0;
    private Long idCliente;
    private String nome;
    private String cpf;
    private List<Endereco> enderecos = new ArrayList<>();
    private List<Telefone> telefones = new ArrayList<>();
    private BigDecimal saldoDevedor = BigDecimal.ZERO;
    private boolean bloqueado;

    public Cliente() {}

    public Cliente(String nome, String cpf) {
        if (nome == null || cpf == null) {
            throw new IllegalArgumentException("Dados inválidos");
        }
        this.idCliente = ++contador;
        this.nome = nome;
        this.cpf = cpf;
        this.saldoDevedor = BigDecimal.ZERO;
        this.bloqueado = false;
    }

    public void adicionarDebito(BigDecimal valor) {
        if (this.bloqueado) {
            throw new IllegalStateException("Cliente bloqueado para compras no fiado");
        }
        if (valor == null ||  valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor do débito deve ser maior que zero");
        }

        this.saldoDevedor = this.saldoDevedor.add(valor);
    }

    public void abaterDebito(BigDecimal valorPago) {
        if (valorPago == null || valorPago.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor do pagamento deve ser maior que zero");
        }
        if (valorPago.compareTo(this.saldoDevedor) > 0) {
            throw new IllegalArgumentException("O valor pago não pode ser maior que o saldo devedor atual (R$ " + this.saldoDevedor + ").");
        }

        this.saldoDevedor = this.saldoDevedor.subtract(valorPago);
    }

    public void bloquear() {
        this.bloqueado = true;
    }

    public void desbloquear() {
        this.bloqueado = false;
    }

    public void adicionarEndereco(Endereco endereco) {
        if (endereco == null) {
            throw new IllegalArgumentException("O endereço não pode ser nulo.");
        }

        this.enderecos.add(endereco);
    }

    public void removerEndereco(Endereco endereco) {
        this.enderecos.remove(endereco);
    }

    public void adicionarTelefone(Telefone telefone) {
        if (telefone == null) {
            throw new IllegalArgumentException("O telefone não pode ser nulo.");
        }

        this.telefones.add(telefone);
    }

    public void removerTelefone(Telefone telefone) {
        this.telefones.remove(telefone);
    }

    public List<Endereco> getEnderecos() {
        return Collections.unmodifiableList(this.enderecos);
    }

    public List<Telefone> getTelefones() {
        return Collections.unmodifiableList(this.telefones);
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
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

    public BigDecimal getSaldoDevedor() {
        return saldoDevedor;
    }

    public boolean isBloqueado() {
        return bloqueado;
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
