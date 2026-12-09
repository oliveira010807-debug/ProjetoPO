package backend;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/** Classe base de todos os utilizadores do sistema (autenticáveis por email + palavra-passe). */
public abstract class Utilizador implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private String nome;
    private String email;
    private String hashPassword;

    protected Utilizador(int id, String nome, String email, String password) {
        this.id = id;
        this.nome = Validacao.texto(nome, "Nome");
        this.email = Validacao.email(email);
        this.hashPassword = hash(Validacao.password(password));
    }

    /** Papel do utilizador (para apresentação). */
    public abstract String getPapel();

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }

    public void setNome(String nome) { this.nome = Validacao.texto(nome, "Nome"); }
    public void setEmail(String email) { this.email = Validacao.email(email); }
    public void setPassword(String password) { this.hashPassword = hash(Validacao.password(password)); }

    public boolean verificarPassword(String password) {
        return password != null && hashPassword.equals(hash(password));
    }

    private static String hash(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(texto.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
