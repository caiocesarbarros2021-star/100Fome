package br.com.cemfome.model;

public class PagamentoPix implements FormaPagamento {
    private final String chavePix;

    public PagamentoPix(String chavePix) {
        if (chavePix == null || chavePix.isBlank()) throw new IllegalArgumentException("Chave Pix obrigatória.");
        this.chavePix = chavePix;
    }

    @Override
    public boolean processarPagamento(double valor) {
        return valor > 0 && !chavePix.isBlank(); // Simulação acadêmica, sem transação real.
    }

    @Override
    public String getDescricao() { return "Pix (simulado)"; }
}
