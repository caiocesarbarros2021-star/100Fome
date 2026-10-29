package br.com.cemfome.model;

public class Entregador extends Usuario {
    private String veiculo;
    private boolean disponivel;

    public Entregador(int id, String nome, String email, String senhaHash, String telefone,
                      String veiculo, boolean disponivel) {
        super(id, nome, email, senhaHash, telefone);
        this.veiculo = veiculo;
        this.disponivel = disponivel;
    }

    public void atualizarEntrega(Pedido pedido, StatusPedido status) {
        pedido.atualizarStatus(status);
    }

    public boolean isDisponivel() { return disponivel; }
    public String getVeiculo() { return veiculo; }

    @Override
    public String obterPermissoes() {
        return "Consultar entregas e atualizar status da entrega.";
    }
}
