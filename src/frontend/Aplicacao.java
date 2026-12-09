package frontend;

import backend.Administrador;
import backend.Gestor;
import backend.Habitante;
import backend.OperacaoInvalidaException;
import backend.Sistema;
import backend.Utilizador;

public class Aplicacao {

    public static void main(String[] args) {
        Sistema sistema;
        try {
            sistema = Sistema.carregar();
        } catch (OperacaoInvalidaException e) {
            System.out.println(e.getMessage());
            return;
        }

        int op;
        do {
            Consola.titulo("GESTÃO DE COLÓNIAS ESPACIAIS");
            System.out.println("1 - Autenticar\n0 - Sair");
            op = Consola.lerInteiro("Opção: ", 0, 1);
            if (op == 1) {
                try {
                    String email = Consola.lerTexto("Email: ");
                    String pass = Consola.lerTexto("Palavra-passe: ");
                    Utilizador u = sistema.autenticar(email, pass);
                    System.out.println("Bem-vindo, " + u.getNome() + " [" + u.getPapel() + "]");
                    abrirMenu(sistema, u);
                } catch (OperacaoInvalidaException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }
        } while (op != 0);

        try {
            sistema.guardar();
        } catch (OperacaoInvalidaException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Até breve!");
    }

    private static void abrirMenu(Sistema sistema, Utilizador u) {
        if (u instanceof Administrador) {
            new MenuAdministrador(sistema).correr();
        } else if (u instanceof Gestor g) {
            new MenuGestor(sistema, g).correr();
        } else if (u instanceof Habitante h) {
            new MenuHabitante(sistema, h).correr();
        }
    }
}
