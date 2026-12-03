import java.util.Scanner;

public class Uni5Exe32 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int p, n;

        System.out.print("Digite o primeiro dia da semana (1-domingo ... 7-sabado): ");
        p = sc.nextInt();

        System.out.print("Digite o numero de dias do mes: ");
        n = sc.nextInt();

        System.out.printf("%4s%4s%4s%4s%4s%4s%4s%n",
                "D", "S", "T", "Q", "Q", "S", "S");

        int coluna;

        for (coluna = 1; coluna < p; coluna++) {
            System.out.printf("%4s", "");
        }

        for (int dia = 1; dia <= n; dia++) {
            System.out.printf("%4d", dia);

            if (coluna == 7) {
                System.out.println();
                coluna = 1;
            } else {
                coluna++;
            }
        }

        sc.close();
    }
}
