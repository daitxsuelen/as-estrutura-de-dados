import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;

public class Menu {

    private ArrayList<Jogador> jogadores = new ArrayList<>();
    private ArrayList<Imovel> imoveis = new ArrayList<>();
    private Tabuleiro tabuleiro;
    private int maxRodadas = 20;
    private double saldoInicial = 1000.0;
    private double salarioVolta = 200.0;

    private Scanner sc = new Scanner(System.in);

    public void iniciar() {

        int op;

        do {
            System.out.println("\n===MENU PRINCIPAL ===");
            System.out.println("1. Gerenciar Jogadores!");
            System.out.println("2. Gerenciar Imóveis!");
            System.out.println("3. Configurações da Partida!");
            System.out.println("4. Iniciar Jogo!");
            System.out.println("0. Sair!");
            System.out.println("Escolha uma opção: ");

            try {
                op = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                sc.nextLine();
                op = -1;
            }

            switch (op) {
                case 1:
                    gerenciarJogadores();
                    break;
                case 2:
                    gerenciarImoveis();
                    break;
                case 3:
                    configuracoes();
                    break;
                case 4:
                    iniciarJogo();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");

            }

        } while (op != 0);
    }

    private void gerenciarJogadores() {
        int op;
        do {
            System.out.println("\n--- Gerenciar Jogadores ---");
            System.out.println("1. Adicionar Jogador!");
            System.out.println("2. Listar Jogadores!!");
            System.out.println("0. Voltar!");
            System.out.println("Opção: ");

            try {
                op = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                sc.nextLine();
                op = -1;
            }

            switch (op) {
                case 1:
                    System.out.print("Nome do jogador: ");
                    String nome = sc.nextLine();
                    Jogador j = new Jogador(nome, saldoInicial);
                    jogadores.add(j);
                    System.out.println("Jogador adicionado: " + nome);
                    break;


                case 2:
                    System.out.println("\nJogadores Cadastrados: ");
                    for (Jogador jog : jogadores) {
                        System.out.println("- " + jog.getNome() + " (Saldo inicial: R$" + jog.getSaldo() + ")");
                    }
                    break;

                case 0:
                    break;
                default:
                    System.out.println("Opção Inválida!!");
            }

        } while (op != 0);
    }

    private void gerenciarImoveis() {

        int op;

        do {
            System.out.println("\n--- Gerenciar Imóveis ---");
            System.out.println("1. Adicionar Imóvel!");
            System.out.println("2. Listar Imóvel!!");
            System.out.println("0. Voltar!");
            System.out.println("Opção: ");

            try {
                op = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                sc.nextLine();
                op = -1;
            }

            switch (op) {
                case 1:
                    System.out.print("Nome do imóvel: ");
                    String nome = sc.nextLine();

                    System.out.print("Preço: ");
                    double preco = sc.nextDouble();

                    System.out.print("Aluguel: ");
                    double aluguel = sc.nextDouble();

                    Imovel im = new Imovel(nome, preco, aluguel);
                    imoveis.add(im);

                    System.out.println("Imóvel adicionado: " + nome);
                    break;


                case 2:
                    System.out.println("Imóveis registrados: ");
                    for (Imovel i : imoveis) {
                        System.out.println("- " + i.getNome() + " (R$ " + i.getPreco() + ") - Aluguel: R$ " + i.getAluguel());
                    }
                    break;

                case 0:
                    break;
                default:
                    System.out.println("Opção Inválida!!");
            }
        } while (op != 0);
    }

    private void configuracoes() {
        System.out.println("\n--- Configurações ---");
        System.out.print("Saldo inicial padrão (atual R$ " + saldoInicial + "): ");
        String s = sc.nextLine();
        if (!s.isEmpty()) saldoInicial = Double.parseDouble(s);

        System.out.print("Salário ao passar pelo INICIO (atual R$" + salarioVolta + "): ");
        s = sc.nextLine();
        if (!s.isEmpty()) salarioVolta = Double.parseDouble(s);

        System.out.print("Máximo de rodadas (atual " + maxRodadas + "): ");
        s = sc.nextLine();
        if (!s.isEmpty()) maxRodadas = Integer.parseInt(s);

        System.out.println("Configurações atualizadas!!");
    }

    private void iniciarJogo() {

        if (jogadores.size() < 2) {
            System.out.println("É necessário no mínimo 2 jogadores iniciais!!");
            return;
        }

        tabuleiro = new Tabuleiro(salarioVolta);

        tabuleiro.adicionarCasa(new Casa("Início", Casa.Tipo.INICIO));

        for (Imovel im : imoveis)
            tabuleiro.adicionarCasa(new Casa(im));
            tabuleiro.adicionarCasa(new Casa("Imposto", Casa.Tipo.IMPOSTO));
            tabuleiro.adicionarCasa(new Casa("Restituição", Casa.Tipo.RESTITUICAO));

        No inicio = tabuleiro.getInicio();
        for (Jogador j : jogadores) {
            j.setPosicao(inicio);
        }

        System.out.println("\n--- Partida Iniciada!!");

        int rodada = 1;
        while (rodada <= maxRodadas && jogadores.size() > 1) {
            System.out.println("\n=== Rodada" + rodada + "===");

            Iterator<Jogador> it = jogadores.iterator();

            while (it.hasNext()) {

                Jogador j = it.next();

                System.out.println("Vez de: " + j.getNome() + "Saldo: RS " + j.getSaldo() + ")");
                System.out.print("Pressionae Enter para a rolagem dos dados...");
                sc.nextLine();

                tabuleiro.moverJogador(j);

                if (j.getSaldo() < 0) {
                    System.out.println(j.getNome() + "foi a falência. Jogador eliminado!");
                    it.remove();
                }

                if (jogadores.size() == 1) break;
            }

            rodada++;
        }

        System.out.println("\n--- Partida Finalizada ---");
        if (jogadores.size() == 1) {
            System.out.println("Vencedor: " + jogadores.get(0).getNome());
        } else {
            System.out.println("Tempo esgotado! Pontuação final: ");
            for (Jogador j : jogadores) {
                System.out.println(j.getNome() + " - R$" + j.getSaldo() + " - R$ " + j.getSaldo());
            }
        }
    }
}

