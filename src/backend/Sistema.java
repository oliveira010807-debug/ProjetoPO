package negocio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Classe central do back-end: guarda todo o estado e implementa as regras de negócio. */
public class Sistema implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String FICHEIRO = "dados.dat";

    private int proxColonia = 1, proxHabitante = 1, proxGestor = 1,
            proxAdmin = 1, proxMissao = 1, proxDescoberta = 1;

    private final List<Colonia> colonias = new ArrayList<>();
    private final List<Habitante> habitantes = new ArrayList<>();
    private final List<Gestor> gestores = new ArrayList<>();
    private final List<Administrador> administradores = new ArrayList<>();

    // ===================== Persistência =====================

    public void guardar() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FICHEIRO))) {
            out.writeObject(this);
        } catch (IOException e) {
            throw new OperacaoInvalidaException("Erro ao guardar os dados: " + e.getMessage());
        }
    }

    public static Sistema carregar() {
        File f = new File(FICHEIRO);
        if (!f.exists()) {
            Sistema s = new Sistema();
            s.administradores.add(new Administrador(s.proxAdmin++, "Administrador", "admin@colonias.pt", "admin"));
            return s;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            return (Sistema) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new OperacaoInvalidaException("Erro ao carregar os dados (" + FICHEIRO + "): " + e.getMessage());
        }
    }

    // ===================== Autenticação =====================

    public Utilizador autenticar(String email, String password) {
        String e = email == null ? "" : email.trim().toLowerCase();
        for (Utilizador u : todosUtilizadores()) {
            if (u.getEmail().equals(e) && u.verificarPassword(password)) {
                return u;
            }
        }
        throw new OperacaoInvalidaException("Email ou palavra-passe incorretos.");
    }

    private List<Utilizador> todosUtilizadores() {
        List<Utilizador> todos = new ArrayList<>();
        todos.addAll(administradores);
        todos.addAll(gestores);
        todos.addAll(habitantes);
        return todos;
    }

    private void verificarEmailLivre(String email) {
        String e = email.trim().toLowerCase();
        for (Utilizador u : todosUtilizadores()) {
            if (u.getEmail().equals(e)) {
                throw new OperacaoInvalidaException("Já existe um utilizador com o email " + e + ".");
            }
        }
    }

    // ===================== Colónias =====================

    public Colonia registarColonia(String nome, String planeta) {
        String n = Validacao.texto(nome, "Nome da colónia");
        for (Colonia c : colonias) {
            if (c.getNome().equalsIgnoreCase(n)) {
                throw new OperacaoInvalidaException("Já existe uma colónia com o nome '" + n + "'.");
            }
        }
        Colonia c = new Colonia(proxColonia, n, planeta);
        proxColonia++;
        colonias.add(c);
        return c;
    }

    public void removerColonia(int id) {
        Colonia c = obterColonia(id);
        if (!c.getHabitantes().isEmpty() || !c.getMissoes().isEmpty()) {
            throw new OperacaoInvalidaException("Só é possível remover colónias sem habitantes nem missões.");
        }
        for (Gestor g : gestores) {
            if (g.getColonia() == c) {
                throw new OperacaoInvalidaException("A colónia ainda tem um gestor associado.");
            }
        }
        colonias.remove(c);
    }

    public Colonia obterColonia(int id) {
        for (Colonia c : colonias) {
            if (c.getId() == id) return c;
        }
        throw new OperacaoInvalidaException("Colónia com ID " + id + " não encontrada.");
    }

    // ===================== Habitantes =====================

    public Cientista criarCientista(String nome, String email, String password, String profissao,
                                    int idColonia, String area) {
        verificarEmailLivre(email);
        Colonia c = obterColonia(idColonia);
        Cientista h = new Cientista(proxHabitante, nome, email, password, profissao, c, area);
        return registarHabitante(h, c);
    }

    public Engenheiro criarEngenheiro(String nome, String email, String password, String profissao,
                                      int idColonia, String especialidade) {
        verificarEmailLivre(email);
        Colonia c = obterColonia(idColonia);
        Engenheiro h = new Engenheiro(proxHabitante, nome, email, password, profissao, c, especialidade);
        return registarHabitante(h, c);
    }

    public Explorador criarExplorador(String nome, String email, String password, String profissao, int idColonia) {
        verificarEmailLivre(email);
        Colonia c = obterColonia(idColonia);
        Explorador h = new Explorador(proxHabitante, nome, email, password, profissao, c);
        return registarHabitante(h, c);
    }

    private <T extends Habitante> T registarHabitante(T h, Colonia c) {
        proxHabitante++;
        habitantes.add(h);
        c.adicionarHabitante(h);
        return h;
    }

    public void removerHabitante(int id) {
        Habitante h = obterHabitante(id);
        if (!h.getDescobertas().isEmpty()) {
            throw new OperacaoInvalidaException("O habitante tem descobertas registadas e não pode ser removido.");
        }
        for (Missao m : h.getMissoes()) {
            if (m.getEstado() != EstadoMissao.PLANEADA) {
                throw new OperacaoInvalidaException(
                        "O habitante participa em missões em curso/concluídas e não pode ser removido.");
            }
        }
        for (Missao m : new ArrayList<>(h.getMissoes())) {
            m.removerParticipante(h);
        }
        h.getColonia().removerHabitante(h);
        habitantes.remove(h);
    }

    public Habitante obterHabitante(int id) {
        for (Habitante h : habitantes) {
            if (h.getId() == id) return h;
        }
        throw new OperacaoInvalidaException("Habitante com ID " + id + " não encontrado.");
    }

    /** Campos vazios mantêm o valor atual. */
    public void alterarDadosHabitante(Habitante h, String nome, String email, String profissao,
                                      String caracteristica, String novaPassword) {
        String n = nome.isBlank() ? null : Validacao.texto(nome, "Nome");
        String e = email.isBlank() ? null : Validacao.email(email);
        String p = profissao.isBlank() ? null : Validacao.texto(profissao, "Profissão");
        String c = caracteristica.isBlank() ? null : Validacao.texto(caracteristica, "Característica");
        String pw = novaPassword.isEmpty() ? null : Validacao.password(novaPassword);
        if (e != null && !e.equals(h.getEmail())) {
            verificarEmailLivre(e);
        }
        // Todas as validações passaram: aplicar.
        if (n != null) h.setNome(n);
        if (e != null) h.setEmail(e);
        if (p != null) h.setProfissao(p);
        if (c != null && h.temCaracteristicaEditavel()) h.setCaracteristica(c);
        if (pw != null) h.setPassword(pw);
    }

    // ===================== Gestores =====================

    public Gestor criarGestor(String nome, String email, String password, int idColonia) {
        verificarEmailLivre(email);
        Colonia c = obterColonia(idColonia);
        Gestor g = new Gestor(proxGestor, nome, email, password, c);
        proxGestor++;
        gestores.add(g);
        return g;
    }

    public void removerGestor(int id) {
        Gestor g = obterGestor(id);
        if (g.getNumMissoes() > 0) {
            throw new OperacaoInvalidaException("O gestor supervisiona missões e não pode ser removido.");
        }
        gestores.remove(g);
    }

    public Gestor obterGestor(int id) {
        for (Gestor g : gestores) {
            if (g.getId() == id) return g;
        }
        throw new OperacaoInvalidaException("Gestor com ID " + id + " não encontrado.");
    }

    // ===================== Missões =====================

    public Missao criarMissao(Gestor gestor, String designacao, String objetivo) {
        String d = Validacao.texto(designacao, "Designação");
        for (Missao m : gestor.getColonia().getMissoes()) {
            if (m.getDesignacao().equalsIgnoreCase(d)) {
                throw new OperacaoInvalidaException("Já existe uma missão com essa designação nesta colónia.");
            }
        }
        Missao m = new Missao(proxMissao, d, objetivo, gestor);
        proxMissao++;
        gestor.getColonia().adicionarMissao(m);
        gestor.adicionarMissao(m);
        return m;
    }

    /** Devolve a missão apenas se for supervisionada pelo gestor indicado. */
    public Missao obterMissaoDoGestor(Gestor gestor, int idMissao) {
        for (Missao m : gestor.getMissoes()) {
            if (m.getId() == idMissao) return m;
        }
        throw new OperacaoInvalidaException("Missão com ID " + idMissao + " não encontrada entre as suas missões.");
    }

    public void adicionarParticipante(Gestor gestor, int idMissao, int idHabitante) {
        obterMissaoDoGestor(gestor, idMissao).adicionarParticipante(obterHabitante(idHabitante));
    }

    public void removerParticipante(Gestor gestor, int idMissao, int idHabitante) {
        obterMissaoDoGestor(gestor, idMissao).removerParticipante(obterHabitante(idHabitante));
    }

    public void iniciarMissao(Gestor gestor, int idMissao) {
        obterMissaoDoGestor(gestor, idMissao).iniciar();
    }

    public void concluirMissao(Gestor gestor, int idMissao) {
        obterMissaoDoGestor(gestor, idMissao).concluir();
    }

    public Descoberta registarDescoberta(Gestor gestor, int idMissao, int idHabitante,
                                         TipoDescoberta tipo, String descricao) {
        Missao m = obterMissaoDoGestor(gestor, idMissao);
        Descoberta d = m.registarDescoberta(proxDescoberta, obterHabitante(idHabitante), tipo, descricao);
        proxDescoberta++;
        return d;
    }

    // ===================== Consultas =====================

    public List<Colonia> getColonias() { return Collections.unmodifiableList(colonias); }
    public List<Habitante> getHabitantes() { return Collections.unmodifiableList(habitantes); }
    public List<Gestor> getGestores() { return Collections.unmodifiableList(gestores); }

    public List<Missao> getMissoes() {
        List<Missao> todas = new ArrayList<>();
        for (Colonia c : colonias) todas.addAll(c.getMissoes());
        return todas;
    }

    public int contarMissoes(EstadoMissao estado) {
        return (int) getMissoes().stream().filter(m -> m.getEstado() == estado).count();
    }

    public int contarDescobertas() {
        return getMissoes().stream().mapToInt(m -> m.getDescobertas().size()).sum();
    }
}
