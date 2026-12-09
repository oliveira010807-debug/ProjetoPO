package negocio;

/** Exceção usada para sinalizar qualquer operação inválida (dados errados, duplicados, regras violadas). */
public class OperacaoInvalidaException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public OperacaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}
