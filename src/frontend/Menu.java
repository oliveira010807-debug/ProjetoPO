package frontend;

import java.util.List;
import negocio.Colonia;
import negocio.OperacaoInvalidaException;
import negocio.Sistema;

public abstract class Menu {
    protected final Sistema sistema;

    protected Menu(Sistema sistema) {
        this.sistema = sistema;
    }

    protected abstract String titulo();
    protected abstract String[] opcoes();
    protected abstract void executar(int opcao);

    /** Ciclo principal do menu; grava os dados após cada operação. */
    public final void correr() {
        int op;
        do {
            Consola.titulo(titulo());
            String[] opcoes = opcoes();
            for (int i = 0; i < opcoes.length; i++) {
                System.out.println((i + 1) + " - " + opcoes[i]);
            }
            System.out.println("0 - Terminar sessão");
            op = Consola.lerInteiro("Opção: ", 0, opcoes.length);
            if (op != 0) {
                try {
                    executar(op);
                    sistema.guardar();
                } catch (OperacaoInvalidaException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }
        } while (op != 0);
    }

    // ----- Auxiliares comuns -----

    protected <T> void listar(List<T> itens, String vazio) {
        if (itens.isEmpty()) {
            throw new OperacaoInvalidaException(vazio);
        }
        itens.forEach(i -> System.out.println("  " + i));
    }

    protected Colonia escolherColonia() {
        listar(sistema.getColonias(), "Não existem colónias registadas.");
        return sistema.obterColonia(Consola.lerInteiro("ID da colónia: "));
    }
}
