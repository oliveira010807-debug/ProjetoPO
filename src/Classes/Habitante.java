package classes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Habitante de uma colónia. Classe abstrata: o tipo concreto define as características específicas. */
public abstract class Habitante extends Utilizador {
    private static final long serialVersionUID = 1L;

    private String profissao;
    private final Colonia colonia;
    private final List<Missao> missoes = new ArrayList<>();
    private final List<Descoberta> descobertas = new ArrayList<>();

    protected Habitante(int id, String nome, String email, String password, String profissao, Colonia colonia) {
        super(id, nome, email, password);
        if (colonia == null) {
            throw new OperacaoInvalidaException("O habitante tem de pertencer a uma colónia.");
        }
        this.profissao = Validacao.texto(profissao, "Profissão");
        this.colonia = colonia;
    }

    /** Tipo do habitante (Cientista, Engenheiro, Explorador). */
    public abstract String getTipo();

    /** Descrição da característica específica do tipo. */
    public abstract String getCaracteristica();

    /** Nome do campo da característica específica (ex.: "Área científica"). */
    public abstract String getRotuloCaracteristica();

    /** Altera a característica específica, se o tipo a tiver. */
    public abstract void setCaracteristica(String valor);

    /** Indica se o tipo tem característica editável. */
    public boolean temCaracteristicaEditavel() { return true; }

    @Override
    public String getPapel() { return "Habitante (" + getTipo() + ")"; }

    public String getProfissao() { return profissao; }
    public void setProfissao(String profissao) { this.profissao = Validacao.texto(profissao, "Profissão"); }
    public Colonia getColonia() { return colonia; }

    public List<Missao> getMissoes() { return Collections.unmodifiableList(missoes); }
    public List<Descoberta> getDescobertas() { return Collections.unmodifiableList(descobertas); }

    // ----- Estatísticas calculadas automaticamente -----

    /** Número de missões realizadas (concluídas) em que participou. */
    public int getNumMissoesRealizadas() {
        return (int) missoes.stream().filter(m -> m.getEstado() == EstadoMissao.CONCLUIDA).count();
    }

    public int getNumDescobertas() { return descobertas.size(); }

    // ----- Ligações geridas pelas outras entidades -----

    void adicionarMissao(Missao m) { missoes.add(m); }
    void removerMissao(Missao m) { missoes.remove(m); }
    void adicionarDescoberta(Descoberta d) { descobertas.add(d); }

    @Override
    public String toString() {
        return "[" + getId() + "] " + getNome() + " (" + getTipo() + ") - " + getEmail()
                + " - Colónia: " + colonia.getNome();
    }
}
