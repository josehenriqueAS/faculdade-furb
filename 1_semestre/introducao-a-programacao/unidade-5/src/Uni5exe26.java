import java.util.Scanner;

public class Uni5exe26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double valorMaximo;
        double pedagio;
        int distancia;
        int totalTrechos = 0;
        int acimaLimite = 0;
        int trecho150 = 0;

        System.out.print("Valor máximo de pedágio: ");
        valorMaximo = sc.nextDouble();

        System.out.print("Pedágio: ");
        pedagio = sc.nextDouble();

        while (pedagio >= 0) {
            System.out.print("Distância: ");
            distancia = sc.nextInt();
            totalTrechos++;

            if (pedagio > valorMaximo) {
                acimaLimite++;
            }
            if (distancia > 150 && pedagio <= valorMaximo) {
                trecho150++;
            }
            System.out.println("Pedágio: ");
            pedagio = sc.nextDouble();

        }
        System.out.println("Quantidade de trechos acima do valor máximo: " + acimaLimite);
        System.out.println("Quantidade de trechos informados: " + totalTrechos);
        System.out.println("Quantidade de trechos com mais de 150 km e pedágio aceito: " + trecho150);

    }
}
