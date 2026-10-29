package br.com.cemfome.model;

public abstract class Usuario {
    private final int id;
    private String nome;
    private String email;
    private String senhaHash;
    private String telefone;

    public Usuario(int id, String nome, String email, String senhaHash, String telefone) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senhaHash = senhaHash;
        this.telefone = telefone;
    }

    public boolean autenticar(String email, String senha) {
        return this.email.equalsIgnoreCase(email) && this.senhaHash.equals(senha);
    }

    public void alterarSenha(String atual, String nova) {
        if (senhaHash.equals(atual) && nova != null && !nova.isBlank()) {
            senhaHash = nova;
        } else {
            throw new IllegalArgumentException("Senha atual inválida ou nova senha vazia.");
        }
    }

    public abstract String obterPermissoes();

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome obrigatório.");
        this.nome = nome;
    }
}
