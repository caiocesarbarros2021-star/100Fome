package br.com.cemfome.model;

public class ItemPedido {
    private final Produto produto;
    private final int quantidade;
    private final double precoUnitario;

    public ItemPedido(Produto produto, int quantidade) {
        if (produto == null || !produto.isDisponivel()) throw new IllegalArgumentException("Produto indisponível.");
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = produto.getPreco(); // Congela o preço no momento da compra.
    }

    public double calcularSubtotal() { return precoUnitario * quantidade; }
    public Produto getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
}
