package backend;

import java.io.Serializable;
import java.time.LocalDate;

public class Descoberta implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final Missao missao;
    private final Habitante habitante;
    private final TipoDescoberta tipo;
    private final LocalDate data;
    private final String descricao;

    Descoberta(int id, Missao missao, Habitante habitante, TipoDescoberta tipo, String descricao) {
        if (tipo == null) {
            throw new OperacaoInvalidaException("Tipo de descoberta inválido.");
        }
        this.id = id;
        this.missao = missao;
        this.habitante = habitante;
        this.tipo = tipo;
        this.data = LocalDate.now();
        this.descricao = Validacao.texto(descricao, "Descrição");
    }

    public int getId() { return id; }
    public Missao getMissao() { return missao; }
    public Habitante getHabitante() { return habitante; }
    public TipoDescoberta getTipo() { return tipo; }
    public LocalDate getData() { return data; }
    public String getDescricao() { return descricao; }

    @Override
    public String toString() {
        return "[" + id + "] " + tipo + " | " + data + " | Missão: " + missao.getDesignacao()
                + " | Por: " + habitante.getNome() + " | " + descricao;
    }
}
