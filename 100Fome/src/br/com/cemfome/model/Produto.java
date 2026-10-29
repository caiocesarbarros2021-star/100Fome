package br.com.cemfome.model;

public class Produto {
    private final int id;
    private String nome;
    private double preco;
    private boolean disponivel;

    public Produto(int id, String nome, double preco, boolean disponivel) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome obrigatório.");
        if (preco < 0) throw new IllegalArgumentException("Preço não pode ser negativo.");
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.disponivel = disponivel;
    }

    public void atualizarPreco(double novoPreco) {
        if (novoPreco < 0) throw new IllegalArgumentException("Preço não pode ser negativo.");
        preco = novoPreco;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
}
