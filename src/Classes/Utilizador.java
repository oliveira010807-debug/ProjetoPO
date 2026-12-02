package classes;

import java.io.Serializable;

/** Classe base de todos os utilizadores do sistema (autenticáveis por email + palavra-passe). */
public abstract class Utilizador implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private String nome;
    private String email;
    private String password;

    protected Utilizador(int id, String nome, String email, String password) {
        this.id = id;
        this.nome = Validacao.texto(nome, "Nome");
        this.email = Validacao.email(email);
        this.password = Validacao.password(password);
    }

    public abstract String getPapel();

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }

    public void setNome(String nome) { this.nome = Validacao.texto(nome, "Nome"); }
    public void setEmail(String email) { this.email = Validacao.email(email); }
    public void setPassword(String password) { this.password = Validacao.password(password); }

    public boolean verificarPassword(String password) {
        return password != null && this.password.equals(password);
    }
}