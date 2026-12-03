import java.util.Scanner;

public class Uni4Exe1022 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Digite o numerador N1");
    int n1 = sc.nextInt();
    System.out.println("Digite o denominador D1");
    int d1 = sc.nextInt();
    System.out.println("Digite o numerador N2");
    int n2 = sc.nextInt();
    System.out.println("Digite o denominador D2");
    int d2 = sc.nextInt();

    int soma = (n1 * d2 + n2 * d1) / (d1*d2);
    int subtração = (n1 * d2 - n2 * d1) / (d1 * d2);
    int multiplicacao = (n1 * n2) / (d1*d2);
    int divisao = (n1 / d1) / (n2 / d2);

    
}
    
}