import java.util.Random;

public class Tabuleiro {

    private ListaCircular casas;
    private double salarioVolta;
    private Random random = new Random();

    public Tabuleiro(double salario) {
        casas = new ListaCircular();
        this.salarioVolta = salario;
    }

    public void adicionarCasa(Casa c) {
        casas.inserir(c);
    }

    public No getInicio() {
        return casas.getInicio();
    }

    public int jogarDado() {
        return random.nextInt(6) + 1;
    }

    public void moverJogador(Jogador j) {

        if (j.getPosicao() == null) {
            j.setPosicao(getInicio());

        }

        int d1 = jogarDado();
        int d2 = jogarDado();
        int total = d1 + d2;

        System.out.println(j.getNome() + " rolou " + d1 + " e " + d2 + " = " + total);

        No atual = j.getPosicao();

        for (int i = 0; i < total; i++) {
            atual = atual.proximo;

            if (atual.dado.getTipo() == Casa.Tipo.INICIO) {
                j.adicionarSaldo(salarioVolta);
                System.out.println("Recebeu salário de R$ " + salarioVolta);
            }
        }

        j.setPosicao(atual);

        aplicarEfeito(j, atual);
    }

    public void aplicarEfeito(Jogador j, No casaAtual) {

        Casa c = casaAtual.dado;

        switch (c.getTipo()) {
            case INICIO:
                System.out.println(j.getNome() + "está no início!!");
                break;


            case IMPOSTO:
                double imposto = j.getSaldo() * 0.05;
                j.removerSaldo(imposto);
                System.out.println(j.getNome() + "pagou R$" + imposto + "de imposto!!");
                break;

            case RESTITUICAO:
                double rest = salarioVolta * 0.10;
                j.adicionarSaldo(rest);
                System.out.println(j.getNome() + "recebeu restituição de R$ " + rest);
                break;

            case IMOVEL:
                Imovel im = c.getImovel();

                if (im.getDono() == null) {
                    if (j.getSaldo() >= im.getPreco()) {
                        j.removerSaldo(im.getPreco());
                        im.setDono(j);
                        j.comprarImovel(im);
                    } else {
                        System.out.println("Saldo insuficiente para comprar.");
                    }

                } else if (im.getDono() != j) {
                    double aluguel = im.getAluguel();
                    j.removerSaldo(aluguel);
                    im.getDono().adicionarSaldo(aluguel);

                    System.out.println(j.getNome() + "pegou aluguel de R$" + aluguel + "para" +
                            im.getDono().getNome());
                } else {
                    System.out.println(j.getNome() + "Está na própria propriedade!!");
                }
                break;
        }
    }
}
