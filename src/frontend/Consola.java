package frontend;

import java.util.Scanner;

/** Utilitários de entrada/saída em modo texto, com tratamento de erros de leitura. */
public final class Consola {
    private static final Scanner IN = new Scanner(System.in);

    private Consola() { }

    public static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return IN.nextLine().trim();
    }

    public static int lerInteiro(String mensagem) {
        return lerInteiro(mensagem, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public static int lerInteiro(String mensagem, int min, int max) {
        while (true) {
            try {
                int v = Integer.parseInt(lerTexto(mensagem));
                if (v >= min && v <= max) return v;
                System.out.println("Valor fora do intervalo [" + min + ", " + max + "].");
            } catch (NumberFormatException e) {
                System.out.println("Introduza um número inteiro válido.");
            }
        }
    }

    public static boolean confirmar(String mensagem) {
        while (true) {
            String r = lerTexto(mensagem + " (s/n): ").toLowerCase();
            if (r.equals("s")) return true;
            if (r.equals("n")) return false;
            System.out.println("Responda 's' ou 'n'.");
        }
    }

    public static void titulo(String texto) {
        System.out.println("\n==============================");
        System.out.println(" " + texto);
        System.out.println("==============================");
    }
}
