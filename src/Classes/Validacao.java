package classes;

/** Métodos utilitários de validação de dados de entrada. */
final class Validacao {
    private Validacao() { }

    static String texto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new OperacaoInvalidaException(campo + " não pode estar vazio.");
        }
        return valor.trim();
    }

    static String email(String valor) {
        String e = texto(valor, "Email").toLowerCase();
        if (!e.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            throw new OperacaoInvalidaException("Email inválido.");
        }
        return e;
    }

    static String password(String valor) {
        if (valor == null || valor.length() < 4) {
            throw new OperacaoInvalidaException("A palavra-passe deve ter pelo menos 4 caracteres.");
        }
        return valor;
    }
}
