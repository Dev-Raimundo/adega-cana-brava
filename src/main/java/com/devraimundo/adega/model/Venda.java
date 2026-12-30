package com.devraimundo.adega.model;

import com.devraimundo.adega.enums.FormaPagamento;
import com.devraimundo.adega.enums.StatusVenda;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Venda {
    private static long contador = 0;
    private Long idVenda;
    private Usuario usuario;
    private Cliente cliente;
    private LocalDateTime dataHora;
    private List<ItemConsumivel> itens = new ArrayList<>();
    private BigDecimal desconto;
    private BigDecimal valorTotal;
    private FormaPagamento formaPagamento;
    private StatusVenda statusVenda;

    public Venda() {}

    public Venda(Usuario usuario, FormaPagamento formaPagamento) {
        this.idVenda = ++contador;
        this.usuario = usuario;
        this.formaPagamento = formaPagamento;
        this.dataHora = LocalDateTime.now();
        this.desconto = BigDecimal.ZERO;
        this.valorTotal = BigDecimal.ZERO;
        this.statusVenda = StatusVenda.AGUARDANDO_PAGAMENTO;
    }

    public void adicionarItemConsumivel(ItemConsumivel itemConsumivel) {
        validarVendaAberta();
        if (itemConsumivel == null) {
            throw new IllegalArgumentException("Item não pode ser nulo.");
        }
        this.itens.add(itemConsumivel);
        recalcularValorTotal();
    }

    public void removerItemConsumivel(ItemConsumivel itemConsumivel) {
        validarVendaAberta();
        this.itens.remove(itemConsumivel);
        recalcularValorTotal();
    }

    private BigDecimal calcularSubtotal() {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (ItemConsumivel itemConsumivel : this.itens) {
            subtotal = subtotal.add(itemConsumivel.getSubTotal());
        }
        return subtotal;
    }

    private void recalcularValorTotal() {
        BigDecimal total = calcularSubtotal();
        if (this.desconto != null && this.desconto.compareTo(BigDecimal.ZERO) > 0) {
            total = total.subtract(this.desconto);
        }
        if (total.compareTo(BigDecimal.ZERO) < 0) {
            total = BigDecimal.ZERO;
        }
        this.valorTotal = total;
    }

    public void aplicarDesconto(BigDecimal desconto) {
        validarVendaAberta();
        if (this.desconto == null || desconto.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Desconto inválido");
        }
        if (desconto.compareTo(calcularSubtotal()) > 0) {
            throw new IllegalArgumentException("O desconto não pode ser maior que o subtotal da venda.");
        }
        this.desconto = desconto;
        recalcularValorTotal();
    }

    public void vincularClienteFiado(Cliente cliente) {
        validarVendaAberta();
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inválido.");
        }
        if (cliente.isBloqueado()){
            throw new IllegalStateException("Cliente bloqueado: venda no fiado não permitida");
        }
        this.cliente = cliente;
        this.formaPagamento = FormaPagamento.FIADO;
    }

    private void validarVendaAberta() {
        if (this.statusVenda != StatusVenda.AGUARDANDO_PAGAMENTO) {
            throw new IllegalStateException("Não é possivel alterar uma venda já concluída ou cancelada");
        }
    }

    public void concluirVenda() {
        validarVendaAberta();
        if (this.itens.isEmpty()) {
            throw new IllegalArgumentException("Não é possivel concluir uma venda sem itens");
        }
        if (this.formaPagamento == FormaPagamento.FIADO && this.cliente == null) {
            throw new IllegalStateException("Vendas na modalidade FIADO exigem um cliente vinculado");
        }
    }

    public void cancelarVenda() {
        if (this.statusVenda == StatusVenda.CANCELADA) {
            throw new IllegalStateException("Está venda já se encontra cancelada");
        }
        this.statusVenda = StatusVenda.CANCELADA;
    }

    public Long getIdVenda() {
        return idVenda;
    }

    public void setIdVenda(Long idVenda) {
        this.idVenda = idVenda;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public List<ItemConsumivel> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public BigDecimal getDesconto() {
        return desconto;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public StatusVenda getStatusVenda() {
        return statusVenda;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Venda venda = (Venda) o;
        return Objects.equals(getIdVenda(), venda.getIdVenda());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdVenda());
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        StringBuilder sb = new StringBuilder();

        sb.append("==================================================\n");
        sb.append(String.format("VENDA #%03d  |  Status: %s\n", idVenda, statusVenda));
        sb.append(String.format("Data/Hora : %s\n", dataHora != null ? dataHora.format(fmt) : "N/A"));
        sb.append(String.format("Vendedor  : %s\n", usuario != null ? usuario.getNome() : "N/A"));
        sb.append(String.format("Cliente   : %s\n", cliente != null ? cliente.getNome() : "Consumidor Final"));
        sb.append("--------------------------------------------------\n");
        sb.append("ITENS:\n");

        if (itens.isEmpty()) {
            sb.append("  (Nenhum item registrado)\n");
        } else {
            for (ItemConsumivel item : itens) {
                sb.append("  - ").append(item).append("\n"); // Usa o toString() do ItemConsumivel
            }
        }

        sb.append("--------------------------------------------------\n");
        sb.append(String.format("Pagamento : %s\n", formaPagamento));
        sb.append(String.format("Desconto  : R$ %.2f\n", desconto != null ? desconto : BigDecimal.ZERO));
        sb.append(String.format("TOTAL     : R$ %.2f\n", valorTotal != null ? valorTotal : BigDecimal.ZERO));
        sb.append("==================================================");

        return sb.toString();
    }
}
