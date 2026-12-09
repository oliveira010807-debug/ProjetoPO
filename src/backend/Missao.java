package negocio;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Missao implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final String designacao;
    private final String objetivo;
    private final Colonia colonia;
    private final Gestor gestor;
    private final List<Habitante> equipa = new ArrayList<>();
    private final List<Descoberta> descobertas = new ArrayList<>();
    private EstadoMissao estado = EstadoMissao.PLANEADA;

    Missao(int id, String designacao, String objetivo, Gestor gestor) {
        this.id = id;
        this.designacao = Validacao.texto(designacao, "Designação");
        this.objetivo = Validacao.texto(objetivo, "Objetivo");
        this.gestor = gestor;
        this.colonia = gestor.getColonia();
    }

    public int getId() { return id; }
    public String getDesignacao() { return designacao; }
    public String getObjetivo() { return objetivo; }
    public Colonia getColonia() { return colonia; }
    public Gestor getGestor() { return gestor; }
    public EstadoMissao getEstado() { return estado; }
    public List<Habitante> getEquipa() { return Collections.unmodifiableList(equipa); }
    public List<Descoberta> getDescobertas() { return Collections.unmodifiableList(descobertas); }

    public void adicionarParticipante(Habitante h) {
        if (estado == EstadoMissao.CONCLUIDA) {
            throw new OperacaoInvalidaException("Não é possível alterar a equipa de uma missão concluída.");
        }
        if (h.getColonia() != colonia) {
            throw new OperacaoInvalidaException("O habitante não pertence à colónia da missão.");
        }
        if (equipa.contains(h)) {
            throw new OperacaoInvalidaException("O habitante já faz parte da equipa.");
        }
        equipa.add(h);
        h.adicionarMissao(this);
    }

    public void removerParticipante(Habitante h) {
        if (estado == EstadoMissao.CONCLUIDA) {
            throw new OperacaoInvalidaException("Não é possível alterar a equipa de uma missão concluída.");
        }
        if (!equipa.contains(h)) {
            throw new OperacaoInvalidaException("O habitante não faz parte da equipa.");
        }
        for (Descoberta d : descobertas) {
            if (d.getHabitante() == h) {
                throw new OperacaoInvalidaException("O habitante já registou descobertas nesta missão.");
            }
        }
        equipa.remove(h);
        h.removerMissao(this);
    }

    public void iniciar() {
        if (estado != EstadoMissao.PLANEADA) {
            throw new OperacaoInvalidaException("Só é possível iniciar missões planeadas.");
        }
        if (equipa.isEmpty()) {
            throw new OperacaoInvalidaException("A missão não tem participantes.");
        }
        estado = EstadoMissao.EM_CURSO;
    }

    public void concluir() {
        if (estado != EstadoMissao.EM_CURSO) {
            throw new OperacaoInvalidaException("Só é possível concluir missões em curso.");
        }
        estado = EstadoMissao.CONCLUIDA;
    }

    Descoberta registarDescoberta(int idDescoberta, Habitante h, TipoDescoberta tipo, String descricao) {
        if (estado != EstadoMissao.EM_CURSO) {
            throw new OperacaoInvalidaException("Só se podem registar descobertas em missões em curso.");
        }
        if (!equipa.contains(h)) {
            throw new OperacaoInvalidaException("O habitante não participa nesta missão.");
        }
        Descoberta d = new Descoberta(idDescoberta, this, h, tipo, descricao);
        descobertas.add(d);
        h.adicionarDescoberta(d);
        return d;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + designacao + " | " + estado + " | Colónia: " + colonia.getNome()
                + " | Gestor: " + gestor.getNome() + " | Equipa: " + equipa.size()
                + " | Descobertas: " + descobertas.size();
    }
}
