import java.util.Scanner;

public class Uni2Exe04 {
    public static void main(String[] args) {Scanner sc = new Scanner(System.in);
        float valorUm, valorDois;

        System.out.println("Digite o valor Um");
        valorUm = sc.nextFloat();
        System.out.println("Digite o valor dois");
        valorDois = sc.nextFloat();

        float media = (valorUm * 3.5f + valorDois * 7.5f ) / 11;

        System.out.println("Media ponderada: " + media);

        sc.close();


        
    }
}
