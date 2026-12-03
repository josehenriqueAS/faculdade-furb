import java.util.Scanner;

public class Uni2Exe02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int valorUm, valorDois;

        System.out.println("Digite o valor Um");
        valorUm = sc.nextInt();
        System.out.println("Digite o valor dois");
        valorDois = sc.nextInt();

        int multiplicacao = (valorUm * valorDois);
        System.out.println("o valor da multplicação é: " + multiplicacao);
        sc.close();


    }
}
