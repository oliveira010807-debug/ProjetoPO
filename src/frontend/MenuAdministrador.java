package frontend;

import backend.Colonia;
import backend.EstadoMissao;
import backend.Missao;
import backend.Sistema;

public class MenuAdministrador extends Menu {

    public MenuAdministrador(Sistema sistema) {
        super(sistema);
    }

    @Override protected String titulo() { return "Administrador"; }

    @Override
    protected String[] opcoes() {
        return new String[] {
            "Criar colónia", "Listar colónias", "Remover colónia",
            "Adicionar habitante", "Listar habitantes", "Remover habitante",
            "Adicionar gestor", "Listar gestores", "Remover gestor",
            "Monitorizar estatísticas e missões"
        };
    }

    @Override
    protected void executar(int opcao) {
        switch (opcao) {
            case 1 -> criarColonia();
            case 2 -> listar(sistema.getColonias(), "Não existem colónias registadas.");
            case 3 -> removerColonia();
            case 4 -> adicionarHabitante();
            case 5 -> listar(sistema.getHabitantes(), "Não existem habitantes registados.");
            case 6 -> removerHabitante();
            case 7 -> adicionarGestor();
            case 8 -> listar(sistema.getGestores(), "Não existem gestores registados.");
            case 9 -> removerGestor();
            case 10 -> monitorizar();
            default -> { }
        }
    }

    private void criarColonia() {
        String nome = Consola.lerTexto("Nome da colónia: ");
        String planeta = Consola.lerTexto("Planeta: ");
        Colonia c = sistema.registarColonia(nome, planeta);
        System.out.println("Colónia criada com ID " + c.getId() + ".");
    }

    private void removerColonia() {
        Colonia c = escolherColonia();
        if (Consola.confirmar("Remover a colónia '" + c.getNome() + "'?")) {
            sistema.removerColonia(c.getId());
            System.out.println("Colónia removida.");
        }
    }

    private void adicionarHabitante() {
        Colonia c = escolherColonia();
        System.out.println("1 - Cientista\n2 - Engenheiro\n3 - Explorador");
        int tipo = Consola.lerInteiro("Tipo de habitante: ", 1, 3);
        String nome = Consola.lerTexto("Nome completo: ");
        String email = Consola.lerTexto("Email institucional: ");
        String pass = Consola.lerTexto("Palavra-passe inicial: ");
        String prof = Consola.lerTexto("Profissão: ");
        switch (tipo) {
            case 1 -> {
                String area = Consola.lerTexto("Área científica principal: ");
                sistema.criarCientista(nome, email, pass, prof, c.getId(), area);
            }
            case 2 -> {
                String esp = Consola.lerTexto("Especialidade técnica: ");
                sistema.criarEngenheiro(nome, email, pass, prof, c.getId(), esp);
            }
            default -> sistema.criarExplorador(nome, email, pass, prof, c.getId());
        }
        System.out.println("Habitante adicionado.");
    }

    private void removerHabitante() {
        listar(sistema.getHabitantes(), "Não existem habitantes registados.");
        int id = Consola.lerInteiro("ID do habitante a remover: ");
        if (Consola.confirmar("Confirma a remoção?")) {
            sistema.removerHabitante(id);
            System.out.println("Habitante removido.");
        }
    }

    private void adicionarGestor() {
        Colonia c = escolherColonia();
        String nome = Consola.lerTexto("Nome completo: ");
        String email = Consola.lerTexto("Email: ");
        String pass = Consola.lerTexto("Palavra-passe inicial: ");
        sistema.criarGestor(nome, email, pass, c.getId());
        System.out.println("Gestor adicionado.");
    }

    private void removerGestor() {
        listar(sistema.getGestores(), "Não existem gestores registados.");
        int id = Consola.lerInteiro("ID do gestor a remover: ");
        if (Consola.confirmar("Confirma a remoção?")) {
            sistema.removerGestor(id);
            System.out.println("Gestor removido.");
        }
    }

    private void monitorizar() {
        System.out.println("Colónias: " + sistema.getColonias().size());
        System.out.println("Habitantes: " + sistema.getHabitantes().size());
        System.out.println("Gestores: " + sistema.getGestores().size());
        System.out.println("Descobertas registadas: " + sistema.contarDescobertas());
        for (EstadoMissao e : EstadoMissao.values()) {
            System.out.println("Missões " + e + ": " + sistema.contarMissoes(e));
        }
        System.out.println("\nColónias:");
        sistema.getColonias().forEach(c -> System.out.println("  " + c));
        System.out.println("\nMissões:");
        if (sistema.getMissoes().isEmpty()) System.out.println("  (nenhuma)");
        for (Missao m : sistema.getMissoes()) System.out.println("  " + m);
    }
}
