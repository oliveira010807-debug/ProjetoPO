package negocio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Gestor extends Utilizador {
    private static final long serialVersionUID = 1L;

    private final Colonia colonia;
    private final List<Missao> missoes = new ArrayList<>();

    public Gestor(int id, String nome, String email, String password, Colonia colonia) {
        super(id, nome, email, password);
        if (colonia == null) {
            throw new OperacaoInvalidaException("O gestor tem de estar associado a uma colónia.");
        }
        this.colonia = colonia;
    }

    @Override public String getPapel() { return "Gestor de Colónia"; }

    public Colonia getColonia() { return colonia; }
    public List<Missao> getMissoes() { return Collections.unmodifiableList(missoes); }

    /** Número de missões que supervisiona (calculado). */
    public int getNumMissoes() { return missoes.size(); }

    void adicionarMissao(Missao m) { missoes.add(m); }

    @Override
    public String toString() {
        return "[" + getId() + "] " + getNome() + " - " + getEmail() + " - Colónia: " + colonia.getNome()
                + " - Missões supervisionadas: " + getNumMissoes();
    }
}
