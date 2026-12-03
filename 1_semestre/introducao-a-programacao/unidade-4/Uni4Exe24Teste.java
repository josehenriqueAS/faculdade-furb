import java.util.Scanner;

public class Uni4Exe24Teste {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b, c, opcao;

        System.out.print("Valor 1: ");
        a = sc.nextInt();

        System.out.print("Valor 2: ");
        b = sc.nextInt();

        System.out.print("Valor 3: ");
        c = sc.nextInt();

        System.out.print("Opção: ");
        opcao = sc.nextInt();

        int menor, meio, maior;

        // Descobrir menor, meio e maior usando IF
        if (a <= b && a <= c) {
            menor = a;
            if (b <= c) {
                meio = b;
                maior = c;
            } else {
                meio = c;
                maior = b;
            }
        } else if (b <= a && b <= c) {
            menor = b;
            if (a <= c) {
                meio = a;
                maior = c;
            } else {
                meio = c;
                maior = a;
            }
        } else {
            menor = c;
            if (a <= b) {
                meio = a;
                maior = b;
            } else {
                meio = b;
                maior = a;
            }
        }

        // Menu de opções
        if (opcao == 1) {
            System.out.println(menor + " " + meio + " " + maior);
        } else if (opcao == 2) {
            System.out.println(maior + " " + meio + " " + menor);
        } else if (opcao == 3) {
            System.out.println(menor + " " + maior + " " + meio);
        } else {
            System.out.println("Opção inválida");
        }

        sc.close();
    }
}