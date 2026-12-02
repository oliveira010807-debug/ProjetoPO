package classes;

public class Administrador extends Utilizador {
    private static final long serialVersionUID = 1L;

    public Administrador(int id, String nome, String email, String password) {
        super(id, nome, email, password);
    }

    @Override public String getPapel() { return "Administrador"; }

}
