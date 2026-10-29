package br.com.cemfome.model;

public class Administrador extends Usuario {
    public Administrador(int id, String nome, String email, String senhaHash, String telefone) {
        super(id, nome, email, senhaHash, telefone);
    }

    public void aprovarRestaurante(Restaurante restaurante) {
        System.out.println("Restaurante aprovado: " + restaurante.getNomeFantasia());
    }

    @Override
    public String obterPermissoes() {
        return "Gerenciar usuários e aprovar restaurantes.";
    }
}
