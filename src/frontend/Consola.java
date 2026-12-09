package frontend;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/** Utilitários de entrada/saída em modo texto, com suporte a UTF-8 e validação. */
public final class Consola {
    private static final Scanner IN = new Scanner(System.in, StandardCharsets.UTF_8);

    static {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));
    }

    private Consola() { }

    public static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        if (!IN.hasNextLine()) {
            return "";
        }
        return IN.nextLine().trim();
    }

    public static int lerInteiro(String mensagem) {
        return lerInteiro(mensagem, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public static int lerInteiro(String mensagem, int min, int max) {
        while (true) {
            try {
                int valor = Integer.parseInt(lerTexto(mensagem));
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("Valor fora do intervalo [" + min + ", " + max + "].");
            } catch (NumberFormatException e) {
                System.out.println("Introduza um número inteiro válido.");
            }
        }
    }

    public static boolean confirmar(String mensagem) {
        while (true) {
            String resposta = lerTexto(mensagem + " (s/n): ").toLowerCase();
            if (resposta.equals("s") || resposta.equals("sim")) {
                return true;
            }
            if (resposta.equals("n") || resposta.equals("nao") || resposta.equals("não")) {
                return false;
            }
            System.out.println("Responda 's' ou 'n'.");
        }
    }

    public static void titulo(String texto) {
        System.out.println("\n==============================");
        System.out.println(" " + texto);
        System.out.println("==============================");
    }
}