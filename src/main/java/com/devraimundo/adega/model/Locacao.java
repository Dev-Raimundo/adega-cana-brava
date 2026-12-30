package com.devraimundo.adega.model;

import com.devraimundo.adega.enums.StatusLocacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
        this.idLocacao = ++contador;
        this.usuario = usuario;
        this.cliente = cliente;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
        this.dataRetirada = LocalDateTime.now();
        this.valorMulta = BigDecimal.ZERO;
        this.statusLocacao = StatusLocacao.EM_ANDAMENTO;
    }

    public Long getIdLocacao() {
        return idLocacao;
    }

    public LocalDateTime getDataRetirada() {
        return dataRetirada;
    }

    public LocalDateTime getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    public void setDataDevolucaoPrevista(LocalDateTime dataDevolucaoPrevista) {
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }

    public LocalDateTime getDataDevolucaoReal() {
        return dataDevolucaoReal;
    }

    public void setDataDevolucaoReal(LocalDateTime dataDevolucaoReal) {
        this.dataDevolucaoReal = dataDevolucaoReal;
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

    public void setStatusLocacao(StatusLocacao statusLocacao) {
        this.statusLocacao = statusLocacao;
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
