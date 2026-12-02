package classes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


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

    
    public abstract String getTipo();

    
    public abstract String getCaracteristica();

    
    public abstract String getRotuloCaracteristica();

    
    public abstract void setCaracteristica(String valor);

    
    public boolean temCaracteristicaEditavel() { return true; }

    @Override
    public String getPapel() { return "Habitante (" + getTipo() + ")"; }

    public String getProfissao() { return profissao; }
    public void setProfissao(String profissao) { this.profissao = Validacao.texto(profissao, "Profissão"); }
    public Colonia getColonia() { return colonia; }

    public List<Missao> getMissoes() { return Collections.unmodifiableList(missoes); }
    public List<Descoberta> getDescobertas() { return Collections.unmodifiableList(descobertas); }

    
    public int getNumMissoesRealizadas() {
        return (int) missoes.stream().filter(m -> m.getEstado() == EstadoMissao.CONCLUIDA).count();
    }

    public int getNumDescobertas() { return descobertas.size(); }

    

    void adicionarMissao(Missao m) { missoes.add(m); }
    void removerMissao(Missao m) { missoes.remove(m); }
    void adicionarDescoberta(Descoberta d) { descobertas.add(d); }

    @Override
    public String toString() {
        return "[" + getId() + "] " + getNome() + " (" + getTipo() + ") - " + getEmail()
                + " - Colónia: " + colonia.getNome();
    }
}
