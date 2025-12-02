public class Casa {

    public enum Tipo {
        INICIO, IMOVEL, IMPOSTO, RESTITUICAO
    }

    private String nome;
    private Tipo tipo;
    private Imovel imovel;

    public Casa (String nome, Tipo tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    public Casa(Imovel imovel) {
        this.nome = imovel.getNome();
        this.tipo = Tipo.IMOVEL;
        this.imovel = imovel;
    }

    public String getNome() { return nome; }
    public Tipo getTipo() { return tipo; }
    public Imovel getImovel() { return imovel; }

}
