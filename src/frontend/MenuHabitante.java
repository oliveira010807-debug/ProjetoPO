package frontend;

import negocio.Habitante;
import negocio.Missao;
import negocio.Sistema;

public class MenuHabitante extends Menu {
    private final Habitante habitante;

    public MenuHabitante(Sistema sistema, Habitante habitante) {
        super(sistema);
        this.habitante = habitante;
    }

    @Override protected String titulo() { return "Habitante: " + habitante.getNome(); }

    @Override
    protected String[] opcoes() {
        return new String[] {"Ver dados pessoais", "Editar dados pessoais", "Ver as minhas missões", "Estatísticas pessoais"};
    }

    @Override
    protected void executar(int opcao) {
        switch (opcao) {
            case 1 -> verDados();
            case 2 -> editarDados();
            case 3 -> verMissoes();
            case 4 -> verEstatisticas();
            default -> { }
        }
    }

    private void verDados() {
        System.out.println("ID: " + habitante.getId());
        System.out.println("Nome: " + habitante.getNome());
        System.out.println("Email: " + habitante.getEmail());
        System.out.println("Profissão: " + habitante.getProfissao());
        System.out.println("Tipo: " + habitante.getTipo());
        System.out.println(habitante.getRotuloCaracteristica() + ": " + habitante.getCaracteristica());
        System.out.println("Colónia: " + habitante.getColonia().getNome()
                + " (planeta " + habitante.getColonia().getPlaneta() + ")");
    }

    private void editarDados() {
        System.out.println("(Deixe em branco para manter o valor atual)");
        String nome = Consola.lerTexto("Novo nome [" + habitante.getNome() + "]: ");
        String email = Consola.lerTexto("Novo email [" + habitante.getEmail() + "]: ");
        String prof = Consola.lerTexto("Nova profissão [" + habitante.getProfissao() + "]: ");
        String carac = "";
        if (habitante.temCaracteristicaEditavel()) {
            carac = Consola.lerTexto("Novo valor para '" + habitante.getRotuloCaracteristica()
                    + "' [" + habitante.getCaracteristica() + "]: ");
        }
        String pass = Consola.lerTexto("Nova palavra-passe: ");
        sistema.alterarDadosHabitante(habitante, nome, email, prof, carac, pass);
        System.out.println("Dados atualizados com sucesso.");
    }

    private void verMissoes() {
        if (habitante.getMissoes().isEmpty()) {
            System.out.println("Não participa em nenhuma missão.");
            return;
        }
        for (Missao m : habitante.getMissoes()) {
            System.out.println("  " + m);
            System.out.println("      Objetivo: " + m.getObjetivo());
        }
    }

    private void verEstatisticas() {
        System.out.println("Missões em que participa: " + habitante.getMissoes().size());
        System.out.println("Missões realizadas (concluídas): " + habitante.getNumMissoesRealizadas());
        System.out.println("Descobertas registadas: " + habitante.getNumDescobertas());
    }
}
