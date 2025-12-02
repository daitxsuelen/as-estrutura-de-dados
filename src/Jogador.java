import java.util.ArrayList;

public class Jogador {

    private String nome;
    private double saldo;
    private No posicao;
    private ArrayList<Imovel> propriedades;

    public Jogador(String nome, double saldo) {
        this.nome = nome;
        this.saldo = saldo;
        this.propriedades = new ArrayList<>();
        this.posicao = null;
    }

    public String getNome() {
        return nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public No getPosicao() {
        return posicao;
    }

    public void setPosicao(No posicao) {
        this.posicao = posicao;
    }

    public void adicionarSaldo(double v) {
        saldo += v;
    }

    public void removerSaldo(double v) {
        saldo -= v;
    }

    public void comprarImovel(Imovel i) {
        propriedades.add(i);
    }

    public String listarPropriedades() {
        if (propriedades.isEmpty()) return "Nenhuma";

        StringBuilder sb = new StringBuilder();
        for (Imovel i : propriedades) {
            sb.append(i.getNome()).append(", ");
        }

        if (sb.length() >= 2) sb.setLength(sb.length() - 2);
        return sb.toString();

    }
}



