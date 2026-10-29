package br.com.cemfome.model;

import java.time.LocalDateTime;

public class Pedido {
    private final int id;
    private final Cliente cliente;
    private final Restaurante restaurante;
    private final ItemPedido item;
    private final LocalDateTime dataHora;
    private final double taxaEntrega;
    private final FormaPagamento formaPagamento;
    private StatusPedido status;

    public Pedido(int id, Cliente cliente, Restaurante restaurante, ItemPedido item,
                  double taxaEntrega, FormaPagamento formaPagamento) {
        if (taxaEntrega < 0) throw new IllegalArgumentException("Taxa não pode ser negativa.");
        if (formaPagamento == null) throw new IllegalArgumentException("Forma de pagamento obrigatória.");
        this.id = id;
        this.cliente = cliente;
        this.restaurante = restaurante;
        this.item = item;
        this.taxaEntrega = taxaEntrega;
        this.formaPagamento = formaPagamento;
        this.dataHora = LocalDateTime.now();
        this.status = StatusPedido.CRIADO;
    }

    public double calcularTotal() { return item.calcularSubtotal() + taxaEntrega; }

    public boolean confirmar() {
        if (status != StatusPedido.CRIADO) return false;
        if (!formaPagamento.processarPagamento(calcularTotal())) return false;
        status = StatusPedido.CONFIRMADO;
        return true;
    }

    public void atualizarStatus(StatusPedido novoStatus) {
        if (novoStatus == null) throw new IllegalArgumentException("Status obrigatório.");
        if (status == StatusPedido.ENTREGUE || status == StatusPedido.CANCELADO) {
            throw new IllegalStateException("O pedido já foi finalizado.");
        }
        status = novoStatus;
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Restaurante getRestaurante() { return restaurante; }
    public StatusPedido getStatus() { return status; }
    public LocalDateTime getDataHora() { return dataHora; }
    public FormaPagamento getFormaPagamento() { return formaPagamento; }
}
