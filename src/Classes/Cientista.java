package classes;

public class Cientista extends Habitante {
    private static final long serialVersionUID = 1L;

    private String areaCientifica;

    public Cientista(int id, String nome, String email, String password, String profissao,
                     Colonia colonia, String areaCientifica) {
        super(id, nome, email, password, profissao, colonia);
        this.areaCientifica = Validacao.texto(areaCientifica, "Área científica");
    }

    @Override public String getTipo() { return "Cientista"; }
    @Override public String getCaracteristica() { return areaCientifica; }
    @Override public String getRotuloCaracteristica() { return "Área científica principal"; }
    @Override public void setCaracteristica(String valor) { this.areaCientifica = Validacao.texto(valor, "Área científica"); }

}
