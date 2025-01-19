package brasileiraoif;

import java.util.Scanner;

public class BrasileiraoIF {

    private static Times[] times = new Times[20];
    private static Partida[] partidas = new Partida[100];
    private static int numTimes = 0;
    private static int numPartidas = 0;

    public static void cadastrarPartida() {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o nome do primeiro time:");
        String nomeTime1 = entrada.next();
        Times time1 = buscarTime(nomeTime1);

        System.out.println("Informe o nome do segundo time:");
        String nomeTime2 = entrada.next();
        Times time2 = buscarTime(nomeTime2);

        if (time1 == null || time2 == null) {
            System.out.println("Um dos times nao foi encontrado!");
            return;
        }

        System.out.println("Informe o placar do primeiro time:");
        int golsTime1 = entrada.nextInt();

        System.out.println("Informe o placar do segundo time:");
        int golsTime2 = entrada.nextInt();

        System.out.println("Informe a quantidade de cartoes amarelos do primeiro time:");
        int amarelosTime1 = entrada.nextInt();

        System.out.println("Informe a quantidade de cartoes amarelos do segundo time:");
        int amarelosTime2 = entrada.nextInt();

        System.out.println("Informe a quantidade de cartoes vermelhos do primeiro time:");
        int vermelhosTime1 = entrada.nextInt();

        System.out.println("Informe a quantidade de cartoes vermelhos do segundo time:");
        int vermelhosTime2 = entrada.nextInt();

        Partida partida = new Partida(time1, time2, golsTime1, golsTime2, amarelosTime1, amarelosTime2, vermelhosTime1, vermelhosTime2);
        partida.atualizarTimes();
        partidas[numPartidas++] = partida;
    }

    private static Times buscarTime(String nome) {
        for (int i = 0; i < numTimes; i++) {
            if (times[i].getNome().equalsIgnoreCase(nome)) {
                return times[i];
            }
        }
        return null;
    }

    public static void acessarLider() {
        if (numTimes == 0) {
            System.out.println("Nenhum time cadastrado.");
            return;
        }

        Times lider = times[0];
        for (int i = 1; i < numTimes; i++) {
            if (compararTimes(times[i], lider) > 0) {
                lider = times[i];
            }
        }
        System.out.println("Equipe lider: " + lider.getNome());
        System.out.println("Pontos: " + lider.getPontos());
        System.out.println("Saldo de Gols: " + lider.getSaldoGols());
        System.out.println("Gols Pro: " + lider.getGolsPro());
    }

    public static void listarLibertadores() {
        ordenarTimes();
        System.out.println("Equipes aptas a Libertadores:");
        for (int i = 0; i < Math.min(6, numTimes); i++) {
            System.out.println((i + 1) + " - " + times[i].getNome());
        }
    }

    public static void visualizarRebaixamento() {
        ordenarTimes();
        System.out.println("Equipes em rebaixamento:");
        for (int i = Math.max(numTimes - 4, 0); i < numTimes; i++) {
            System.out.println(times[i].getNome());
        }
    }

    public static void cadastrarTime() {
        if (numPartidas > 0) {
            System.out.println("Nao e possivel cadastrar novo time apos o inicio das partidas.");
            return;
        }
        if (numTimes >= 20) {
            System.out.println("Limite de 20 equipes já foi atingido.");
            return;
        }
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o nome do novo time:");
        String nome = entrada.next();
        times[numTimes++] = new Times(nome, 0, 0, 0, 0, 0);
        System.out.println("Time " + nome + " cadastrado com sucesso!");
    }
//!!!
    private static int compararTimes(Times t1, Times t2) {
        if (t1.getPontos() != t2.getPontos()) return t1.getPontos() - t2.getPontos();
        if (t1.getSaldoGols() != t2.getSaldoGols()) return t1.getSaldoGols() - t2.getSaldoGols();
        if (t1.getGolsPro() != t2.getGolsPro()) return t1.getGolsPro() - t2.getGolsPro();
        if (t1.getMenorQuantCardRed() != t2.getMenorQuantCardRed()) return t2.getMenorQuantCardRed() - t1.getMenorQuantCardRed();
        return t2.getMenorQuantCardYellow() - t1.getMenorQuantCardYellow();
    }

    private static void ordenarTimes() {
        for (int i = 0; i < numTimes - 1; i++) {
            for (int j = 0; j < numTimes - i - 1; j++) {
                if (compararTimes(times[j], times[j + 1]) < 0) { 
                    Times temp = times[j];
                    times[j] = times[j + 1];
                    times[j + 1] = temp;
                }
            }
        }
    }

    public static void menu() {
        Scanner entrada = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 6) {
            System.out.println("Escolha a opcao que deseja:");
            System.out.println("1 - Cadastrar resultados de partidas.");
            System.out.println("2 - Acessar dados da equipe lider.");
            System.out.println("3 - Listar equipes aptas para Libertadores.");
            System.out.println("4 - Visualizar equipes em rebaixamento.");
            System.out.println("5 - Cadastrar nova equipe.");
            System.out.println("6 - Sair.");

            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarPartida();
                    break;
                case 2:
                    acessarLider();
                    break;
                case 3:{
                    if (numTimes > 0) {
                        listarLibertadores();
                    } else {
                        System.out.println("Nenhum time cadastrado.");
                    }
                }
                break;
                case 4: {
                    if (numTimes > 0) {
                        visualizarRebaixamento();
                    } else {
                        System.out.println("Nenhum time cadastrado.");
                    }
                }
                break;
                case 5:
                    cadastrarTime();
                    break;
                case 6:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }
        }

        entrada.close(); 
    }

    public static void main(String[] args) {
        menu(); 
    }
}

