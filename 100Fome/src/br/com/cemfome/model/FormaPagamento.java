package br.com.cemfome.model;

public interface FormaPagamento {
    boolean processarPagamento(double valor);
    String getDescricao();
}
