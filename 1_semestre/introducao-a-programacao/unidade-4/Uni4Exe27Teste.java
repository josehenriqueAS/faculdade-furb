import java.util.Scanner;

public class Uni4Exe27Teste {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int horaChegada, minutoChegada, horaSaida, minutoSaida;
        int chegadaMinConversao, saidaMinConversao, duracaoTotalMinutos;
        int horas, minutos, horasConbradas;
        double precoCobrado;

        System.out.println("Digite a hora de chegada");
        horaChegada = sc.nextInt();

        System.out.println("Digite o minuto de chegada");
        minutoChegada = sc.nextInt();

        System.out.println("Digite a hora de saída");
        horaSaida = sc.nextInt();

        System.out.println("Digite o minuto de saída");
        minutoSaida = sc.nextInt();

        if (horaChegada < 0 || horaChegada > 23 ||
            horaSaida < 0 || horaSaida > 23 ||
            minutoChegada < 0 || minutoChegada > 59 ||
            minutoSaida < 0 || minutoSaida > 59) {

            System.out.println("Dados inválidos, por favor insira dados válidos");

        } else {
            chegadaMinConversao = horaChegada * 60 + minutoChegada;
            saidaMinConversao = horaSaida * 60 + minutoSaida;
            duracaoTotalMinutos = saidaMinConversao - chegadaMinConversao;

            if (duracaoTotalMinutos < 0 || duracaoTotalMinutos > 1440) {
                System.out.println("Dados inválidos");
            } else {
                horas = duracaoTotalMinutos / 60;
                minutos = duracaoTotalMinutos % 60;

                if (duracaoTotalMinutos < 30) {
                    horasConbradas = 1;
                } else {
                    if (minutos >= 30) {
                        horasConbradas = horas + 1;
                    } else {
                        horasConbradas = horas;
                    }

                    if (horasConbradas == 0) {
                        horasConbradas = 1;
                    }
                }

                if (horasConbradas == 1) {
                    precoCobrado = 5.00;
                } else if (horasConbradas == 2) {
                    precoCobrado = 5.00 * 2;
                } else if (horasConbradas == 3) {
                    precoCobrado = (5.00 * 2) + 7.50;
                } else if (horasConbradas == 4) {
                    precoCobrado = (5.00 * 2) + (7.50 * 2);
                } else {
                    precoCobrado = (5.00 * 2) + (7.50 * 2) + (horasConbradas - 4) * 10;
                }

                System.out.println("Tempo estacionado = " + horas + " hora(s) e " + minutos + " minuto(s)");
                System.out.printf("Preço cobrado = R$%.2f\n", precoCobrado);
            }
        }

        sc.close();
    }
}