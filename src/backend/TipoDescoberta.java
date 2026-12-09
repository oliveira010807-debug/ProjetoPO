package backend;

public enum TipoDescoberta {
    INFORMACAO_CIENTIFICA("Informação científica"),
    RECURSO("Recurso"),
    CONDICOES_PLANETA("Condições do planeta");

    private final String descricao;

    TipoDescoberta(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
