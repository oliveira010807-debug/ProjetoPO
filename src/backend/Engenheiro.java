package negocio;

public class Engenheiro extends Habitante {
    private static final long serialVersionUID = 1L;

    private String especialidade;

    public Engenheiro(int id, String nome, String email, String password, String profissao,
                      Colonia colonia, String especialidade) {
        super(id, nome, email, password, profissao, colonia);
        this.especialidade = Validacao.texto(especialidade, "Especialidade técnica");
    }

    @Override public String getTipo() { return "Engenheiro"; }
    @Override public String getCaracteristica() { return especialidade; }
    @Override public String getRotuloCaracteristica() { return "Especialidade técnica"; }
    @Override public void setCaracteristica(String valor) { this.especialidade = Validacao.texto(valor, "Especialidade técnica"); }
}
