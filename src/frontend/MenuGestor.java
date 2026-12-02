package frontend;

import negocio.Descoberta;
import negocio.EstadoMissao;
import negocio.Gestor;
import negocio.Habitante;
import negocio.Missao;
import negocio.OperacaoInvalidaException;
import negocio.Sistema;
import negocio.TipoDescoberta;

public class MenuGestor extends Menu {
    private final Gestor gestor;

    public MenuGestor(Sistema sistema, Gestor gestor) {
        super(sistema);
        this.gestor = gestor;
    }

    @Override protected String titulo() { return "Gestor: " + gestor.getNome() + " (" + gestor.getColonia().getNome() + ")"; }

    @Override
    protected String[] opcoes() {
        return new String[] {
            "Criar missão", "Listar as minhas missões", "Adicionar participante a missão",
            "Remover participante de missão", "Iniciar missão", "Concluir missão",
            "Registar descoberta", "Detalhes e progresso de uma missão", "Resumo por estado"
        };
    }

    @Override
    protected void executar(int opcao) {
        switch (opcao) {
            case 1 -> criarMissao();
            case 2 -> listar(gestor.getMissoes(), "Ainda não supervisiona nenhuma missão.");
            case 3 -> adicionarParticipante();
            case 4 -> removerParticipante();
            case 5 -> { sistema.iniciarMissao(gestor, escolherMissao()); System.out.println("Missão iniciada."); }
            case 6 -> { sistema.concluirMissao(gestor, escolherMissao()); System.out.println("Missão concluída."); }
            case 7 -> registarDescoberta();
            case 8 -> detalhes();
            case 9 -> resumo();
            default -> { }
        }
    }

    private int escolherMissao() {
        listar(gestor.getMissoes(), "Ainda não supervisiona nenhuma missão.");
        return Consola.lerInteiro("ID da missão: ");
    }

    private void criarMissao() {
        String designacao = Consola.lerTexto("Designação: ");
        String objetivo = Consola.lerTexto("Objetivo: ");
        Missao m = sistema.criarMissao(gestor, designacao, objetivo);
        System.out.println("Missão criada com ID " + m.getId() + ".");
    }

    private void adicionarParticipante() {
        int idMissao = escolherMissao();
        System.out.println("Habitantes da colónia:");
        listar(gestor.getColonia().getHabitantes(), "A colónia não tem habitantes.");
        int idHab = Consola.lerInteiro("ID do habitante: ");
        sistema.adicionarParticipante(gestor, idMissao, idHab);
        System.out.println("Participante adicionado.");
    }

    private void removerParticipante() {
        int idMissao = escolherMissao();
        Missao m = sistema.obterMissaoDoGestor(gestor, idMissao);
        listar(m.getEquipa(), "A missão não tem participantes.");
        int idHab = Consola.lerInteiro("ID do habitante a remover: ");
        sistema.removerParticipante(gestor, idMissao, idHab);
        System.out.println("Participante removido.");
    }

    private void registarDescoberta() {
        int idMissao = escolherMissao();
        Missao m = sistema.obterMissaoDoGestor(gestor, idMissao);
        if (m.getEstado() != EstadoMissao.EM_CURSO) {
            throw new OperacaoInvalidaException("A missão tem de estar em curso.");
        }
        listar(m.getEquipa(), "A missão não tem participantes.");
        int idHab = Consola.lerInteiro("ID do habitante responsável: ");
        TipoDescoberta[] tipos = TipoDescoberta.values();
        for (int i = 0; i < tipos.length; i++) {
            System.out.println((i + 1) + " - " + tipos[i]);
        }
        TipoDescoberta tipo = tipos[Consola.lerInteiro("Tipo de descoberta: ", 1, tipos.length) - 1];
        String descricao = Consola.lerTexto("Descrição: ");
        Descoberta d = sistema.registarDescoberta(gestor, idMissao, idHab, tipo, descricao);
        System.out.println("Descoberta registada com ID " + d.getId() + ".");
    }

    private void detalhes() {
        Missao m = sistema.obterMissaoDoGestor(gestor, escolherMissao());
        System.out.println(m);
        System.out.println("Objetivo: " + m.getObjetivo());
        System.out.println("Equipa:");
        if (m.getEquipa().isEmpty()) System.out.println("  (vazia)");
        for (Habitante h : m.getEquipa()) System.out.println("  " + h);
        System.out.println("Descobertas:");
        if (m.getDescobertas().isEmpty()) System.out.println("  (nenhuma)");
        for (Descoberta d : m.getDescobertas()) System.out.println("  " + d);
    }

    private void resumo() {
        for (EstadoMissao e : EstadoMissao.values()) {
            long n = gestor.getMissoes().stream().filter(m -> m.getEstado() == e).count();
            System.out.println(e + ": " + n);
        }
        System.out.println("Total supervisionadas: " + gestor.getNumMissoes());
    }
}
