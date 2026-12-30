package com.devraimundo.adega.model;

import com.devraimundo.adega.enums.StatusLocacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Locacao {
    private static long contador = 0;
    private Long idLocacao;
    private Usuario usuario;
    private Cliente cliente;
    private LocalDateTime dataRetirada;
    private LocalDateTime dataDevolucaoPrevista;
    private LocalDateTime dataDevolucaoReal;
    private List<ItemLocavel> itens = new ArrayList<>();
    private BigDecimal valorMulta;
    private BigDecimal valorTotalLocacao;
    private StatusLocacao statusLocacao;

    public Locacao() {}

    public Locacao(Usuario usuario, Cliente cliente, LocalDateTime dataDevolucaoPrevista) {
        if (usuario == null || cliente == null || dataDevolucaoPrevista == null) {
            throw new IllegalArgumentException("Usuário, cliente e data prevista são obrigatórios.");
        }
        LocalDateTime agora = LocalDateTime.now();
        if (dataDevolucaoPrevista.isBefore(agora)) {
            throw new IllegalArgumentException("A data de devolução prevista não pode ser anterior à retirada.");
        }
        this.idLocacao = ++contador;
        this.usuario = usuario;
        this.cliente = cliente;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
        this.dataRetirada = agora;
        this.valorMulta = BigDecimal.ZERO;
        this.valorTotalLocacao = BigDecimal.ZERO;
        this.statusLocacao = StatusLocacao.EM_ANDAMENTO;
    }

    private BigDecimal calcularSubtotal() {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (ItemLocavel itemLocavel : itens) {
            subtotal = subtotal.add(itemLocavel.getSubTotal());
        }
        return subtotal;
    }

    private void recalcularValorTotalLocacao() {
        BigDecimal total = calcularSubtotal();
        if (this.valorMulta.compareTo(BigDecimal.ZERO) > 0) {
            total = total.add(this.valorMulta);
        }
        this.valorTotalLocacao = total;
    }

    public void aplicarMulta(BigDecimal multa) {
        if (multa == null || multa.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("A multa não pode ser nula ou negativa.");
        }
        this.valorMulta = multa;
        recalcularValorTotalLocacao();
    }

    public void adicionarItemLocavel(ItemLocavel itemLocavel) {
        validarLocacaoAberta();
        if (itemLocavel == null) {
            throw new IllegalArgumentException("Item não pode ser nulo.");
        }
        this.itens.add(itemLocavel);
        recalcularValorTotalLocacao();
    }

    public void removerItemLocavel(ItemLocavel itemLocavel) {
        validarLocacaoAberta();
        this.itens.remove(itemLocavel);
        recalcularValorTotalLocacao();
    }

    public void registrarDevolucao(LocalDateTime dataDevolucao) {
        if (dataDevolucao == null) {
            throw new IllegalArgumentException("A data de devolução não pode ser nula.");
        }
        if (dataDevolucao.isBefore(dataRetirada)) {
            throw new IllegalArgumentException("A data de devolução não pode ser anterior a data de retirada.");
        }
        if (itens.isEmpty()) {
            throw  new IllegalArgumentException("Nenhum ItemLocavel encontrado.");
        }
        this.dataDevolucaoReal = dataDevolucao;
        this.statusLocacao = StatusLocacao.DEVOLVIDO;
    }

    private void validarLocacaoAberta() {
        if (this.statusLocacao == StatusLocacao.DEVOLVIDO) {
            throw new IllegalStateException("Não é possivel alterar uma locação já finalizada");
        }
    }

    public void marcarComoAtrasada() {
        validarLocacaoAberta();
        this.statusLocacao = StatusLocacao.ATRASADO;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<ItemLocavel> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public BigDecimal getValorMulta() {
        return valorMulta;
    }

    public BigDecimal getValorTotalLocacao() {
        return valorTotalLocacao;
    }

    public StatusLocacao getStatusLocacao() {
        return statusLocacao;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Locacao locacao = (Locacao) o;
        return Objects.equals(idLocacao, locacao.idLocacao);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idLocacao);
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String retirada = (dataRetirada != null) ? dataRetirada.format(fmt) : "N/A";
        String prevista = (dataDevolucaoPrevista != null) ? dataDevolucaoPrevista.format(fmt) : "N/A";
        String devolucaoReal = (dataDevolucaoReal != null) ? dataDevolucaoReal.format(fmt) : "Pendente";

        StringBuilder sb = new StringBuilder();
        sb.append("==================================================\n");
        sb.append(String.format("LOCAÇÃO #%03d  |  Status: %s\n", idLocacao, statusLocacao));
        sb.append(String.format("Atendente      : %s\n", usuario != null ? usuario.getNome() : "N/A"));
        sb.append(String.format("Cliente        : %s\n", cliente != null ? cliente.getNome() : "N/A"));
        sb.append(String.format("Retirada       : %s\n", retirada));
        sb.append(String.format("Prev. Devolução: %s\n", prevista));
        sb.append(String.format("Devolução Real : %s\n", devolucaoReal));
        sb.append("--------------------------------------------------\n");
        sb.append("ITENS LOCADOS:\n");

        if (itens.isEmpty()) {
            sb.append("  (Nenhum item registrado)\n");
        } else {
            for (ItemLocavel item : itens) {
                sb.append("  - ").append(item).append("\n"); // Usa o toString() do ItemLocavel
            }
        }

        sb.append("--------------------------------------------------\n");
        sb.append(String.format("Multa Atraso/Avaria: R$ %.2f\n", valorMulta != null ? valorMulta : BigDecimal.ZERO));
        sb.append(String.format("TOTAL LOCAÇÃO      : R$ %.2f\n", valorTotalLocacao != null ? valorTotalLocacao : BigDecimal.ZERO));
        sb.append("==================================================");

        return sb.toString();
    }
}
