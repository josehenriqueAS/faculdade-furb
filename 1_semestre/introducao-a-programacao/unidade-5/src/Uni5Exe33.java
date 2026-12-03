import java.util.Scanner;

public class Uni5Exe33 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int c1 = 0;
        int c2 = 0;
        int c3 = 0;
        int c4 = 0;

        int nulo = 0;
        int branco = 0;

        int voto;
        int total = 0;

        double percentual;

        do {

            System.out.println("\n1 - Candidato 1");
            System.out.println("2 - Candidato 2");
            System.out.println("3 - Candidato 3");
            System.out.println("4 - Candidato 4");
            System.out.println("5 - Nulo");
            System.out.println("6 - Branco");
            System.out.println("0 - Encerrar");

            System.out.print("Digite o voto: ");
            voto = sc.nextInt();

            if (voto == 1) {

                c1++;
                total++;
            }

            else if (voto == 2) {

                c2++;
                total++;
            }

            else if (voto == 3) {

                c3++;
                total++;
            }

            else if (voto == 4) {

                c4++;
                total++;
            }

            else if (voto == 5) {

                nulo++;
                total++;
            }

            else if (voto == 6) {

                branco++;
                total++;
            }

            else if (voto != 0) {

                System.out.println("Opcao incorreta");
            }

        } while (voto != 0);

        percentual = ((nulo + branco) * 100.0) / total;

        System.out.println("\nResultado da eleicao:");

        System.out.println("Candidato 1: " + c1 + " votos");
        System.out.println("Candidato 2: " + c2 + " votos");
        System.out.println("Candidato 3: " + c3 + " votos");
        System.out.println("Candidato 4: " + c4 + " votos");

        System.out.println("Votos nulos:" + nulo);
        System.out.println("Votos em branco: " + branco);

        System.out.println("Percentual de nulos e brancos: " + percentual + "%");

        sc.close();
    }
}