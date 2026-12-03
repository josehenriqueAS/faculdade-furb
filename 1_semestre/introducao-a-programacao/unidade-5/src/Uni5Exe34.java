
import java.util.Scanner;

public class Uni5Exe34 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcao;
        int diarias;
        int contasEncerradas = 0;

        double taxaServico;
        double total;

        String nome;

        do {

            System.out.println("\n1 - Encerrar conta");
            System.out.println("2 - Verificar numero de contas encerradas");
            System.out.println("3 - Sair");

            System.out.print("Digite a opcao: ");
            opcao = sc.nextInt();

            if (opcao == 1) {

                sc.nextLine();

                System.out.print("Digite o nome do hospede: ");
                nome = sc.nextLine();

                System.out.print("Digite o numero de diarias: ");
                diarias = sc.nextInt();

                if (diarias < 15) {

                    taxaServico = 7.50;
                }

                else if (diarias == 15) {

                    taxaServico = 6.50;
                }

                else {

                    taxaServico = 5.00;
                }

                total = (50 * diarias) + (taxaServico * diarias);

                System.out.println("Hospede: " + nome);
                System.out.println("Total a pagar: R$ " + total);

                contasEncerradas++;
            }

            else if (opcao == 2) {

                System.out.println("Numero de contas encerradas: " + contasEncerradas);
            }

            else if (opcao == 3) {

                System.out.println("Programa encerrado");
            }

            else {

                System.out.println("Opcao invalida");
            }

        } while (opcao != 3);

        sc.close();
    }

}

