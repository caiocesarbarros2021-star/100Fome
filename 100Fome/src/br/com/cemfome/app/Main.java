package br.com.cemfome.app;

import br.com.cemfome.model.*;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente(1, "Caio", "caio@email.com", "senha123", "83999990000");
        Restaurante restaurante = new Restaurante(2, "Dono do Sabor", "restaurante@email.com",
                "senha456", "83333330000", "Lanchonete 100Fome", true);
        Produto hambúrguer = new Produto(1, "Hambúrguer", 20.00, true);
        restaurante.cadastrarProduto(hambúrguer);

        FormaPagamento pagamento = new PagamentoPix("pix@100fome");
        Pedido pedido = cliente.realizarPedido(1001, restaurante, hambúrguer, 2, 4.50, pagamento);

        System.out.println("=== 100Fome ===");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Restaurante: " + restaurante.getNomeFantasia());
        System.out.println("Produto: " + hambúrguer.getNome() + " x2");
        System.out.printf("Total: R$ %.2f%n", pedido.calcularTotal());
        System.out.println("Pagamento: " + pagamento.getDescricao());

        if (pedido.confirmar()) {
            System.out.println("Pedido confirmado!");
            pedido.atualizarStatus(StatusPedido.EM_PREPARO);
            System.out.println("Status atual: " + pedido.getStatus());
        } else {
            System.out.println("Não foi possível confirmar o pedido.");
        }
    }
}
