import java.util.Scanner;

public class Uni2Exe01 {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int valorUm, valorDois;

        System.out.println("Digite o primeiro valor");
        valorUm = sc.nextInt();
        System.out.println("Digite o segundo valor");
        valorDois = sc.nextInt();

        int soma = valorUm + valorDois;
        System.out.println(" A soma é: " + soma);
        sc.close();
    }
}