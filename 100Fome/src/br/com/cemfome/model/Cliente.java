package br.com.cemfome.model;

public class Cliente extends Usuario {
    public Cliente(int id, String nome, String email, String senhaHash, String telefone) {
        super(id, nome, email, senhaHash, telefone);
    }

    @Override
    public String obterPermissoes() {
        return "Pesquisar restaurantes, montar carrinho, realizar pedidos e avaliar.";
    }

    public Pedido realizarPedido(int idPedido, Restaurante restaurante, Produto produto,
                                 int quantidade, double taxaEntrega, FormaPagamento pagamento) {
        if (!restaurante.estaAberto()) {
            throw new IllegalStateException("O restaurante está fechado.");
        }
        ItemPedido item = new ItemPedido(produto, quantidade);
        return new Pedido(idPedido, this, restaurante, item, taxaEntrega, pagamento);
    }
}
