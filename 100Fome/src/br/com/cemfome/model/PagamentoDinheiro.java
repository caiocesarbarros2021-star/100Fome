package br.com.cemfome.model;

public class PagamentoDinheiro implements FormaPagamento {
    private final double trocoPara;

    public PagamentoDinheiro(double trocoPara) {
        if (trocoPara < 0) throw new IllegalArgumentException("Valor para troco inválido.");
        this.trocoPara = trocoPara;
    }

    @Override
    public boolean processarPagamento(double valor) {
        return valor > 0 && (trocoPara == 0 || trocoPara >= valor);
    }

    @Override
    public String getDescricao() { return "Dinheiro (simulado)"; }
}
