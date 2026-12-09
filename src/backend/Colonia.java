package backend;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Colonia implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private String nome;
    private String planeta;
    private final List<Habitante> habitantes = new ArrayList<>();
    private final List<Missao> missoes = new ArrayList<>();

    public Colonia(int id, String nome, String planeta) {
        this.id = id;
        this.nome = Validacao.texto(nome, "Nome da colónia");
        this.planeta = Validacao.texto(planeta, "Planeta");
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getPlaneta() { return planeta; }

    public void setNome(String nome) { this.nome = Validacao.texto(nome, "Nome da colónia"); }
    public void setPlaneta(String planeta) { this.planeta = Validacao.texto(planeta, "Planeta"); }

    public List<Habitante> getHabitantes() { return Collections.unmodifiableList(habitantes); }
    public List<Missao> getMissoes() { return Collections.unmodifiableList(missoes); }

    /** Número de missões concluídas (calculado). */
    public int getNumMissoesConcluidas() {
        return (int) missoes.stream().filter(m -> m.getEstado() == EstadoMissao.CONCLUIDA).count();
    }

    void adicionarHabitante(Habitante h) { habitantes.add(h); }
    void removerHabitante(Habitante h) { habitantes.remove(h); }
    void adicionarMissao(Missao m) { missoes.add(m); }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " (planeta " + planeta + ") - " + habitantes.size()
                + " habitantes, " + missoes.size() + " missões, " + getNumMissoesConcluidas() + " concluídas";
    }
}
