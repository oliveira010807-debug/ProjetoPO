package negocio;

public class Explorador extends Habitante {
    private static final long serialVersionUID = 1L;

    public Explorador(int id, String nome, String email, String password, String profissao, Colonia colonia) {
        super(id, nome, email, password, profissao, colonia);
    }

    @Override public String getTipo() { return "Explorador"; }
    @Override public String getCaracteristica() { return "(sem características específicas)"; }
    @Override public String getRotuloCaracteristica() { return "Característica"; }
    @Override public boolean temCaracteristicaEditavel() { return false; }

    @Override
    public void setCaracteristica(String valor) {
        throw new OperacaoInvalidaException("Um explorador não tem características específicas.");
    }
}
