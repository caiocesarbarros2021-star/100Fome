package br.com.cemfome.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Restaurante extends Usuario {
    private String nomeFantasia;
    private boolean aberto;
    private final List<Produto> cardapio = new ArrayList<>();

    public Restaurante(int id, String nome, String email, String senhaHash, String telefone,
                       String nomeFantasia, boolean aberto) {
        super(id, nome, email, senhaHash, telefone);
        this.nomeFantasia = nomeFantasia;
        this.aberto = aberto;
    }

    public void cadastrarProduto(Produto produto) { cardapio.add(produto); }
    public boolean estaAberto() { return aberto; }
    public void setAberto(boolean aberto) { this.aberto = aberto; }
    public String getNomeFantasia() { return nomeFantasia; }
    public List<Produto> getCardapio() { return Collections.unmodifiableList(cardapio); }

    @Override
    public String obterPermissoes() {
        return "Gerenciar cardápio, abrir/fechar e receber pedidos.";
    }
}
