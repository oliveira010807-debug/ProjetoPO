package negocio;

public enum EstadoMissao {
    PLANEADA("Planeada"), EM_CURSO("Em curso"), CONCLUIDA("Concluída");

    private final String descricao;

    EstadoMissao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
