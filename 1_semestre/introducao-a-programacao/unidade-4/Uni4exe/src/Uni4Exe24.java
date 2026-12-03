import java.util.Scanner;

public class Uni4Exe24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        int valor1 = scanner.nextInt();
        System.out.print("Digite o segundo valor: ");
        int valor2 = scanner.nextInt();
        System.out.print("Digite o terceiro valor: ");
        int valor3 = scanner.nextInt();
        System.out.print("Digite a opção (1, 2 ou 3): ");
        int opcao = scanner.nextInt();

        int menor;
        int meio;
        int maior;

        if (valor1 <= valor2 && valor1 <= valor3) {
            menor = valor1;
            if (valor2 <= valor3) {
                meio = valor2;
                maior = valor3;
            } else {
                meio = valor3;
                maior = valor2;
            }
        } else if (valor2 <= valor1 && valor2 <= valor3) {
            menor = valor2;
            if (valor1 <= valor3) {
                meio = valor1;
                maior = valor3;
            } else {
                meio = valor3;
                maior = valor1;
            }
        } else {
            menor = valor3;
            if (valor1 <= valor2) {
                meio = valor1;
                maior = valor2;
            } else {
                meio = valor2;
                maior = valor1;
            }
        }

        switch (opcao) {
            case 1:
                System.out.printf("%d %d %d%n", menor, meio, maior);
                break;
            case 2:
                System.out.printf("%d %d %d%n", maior, meio, menor);
                break;
            case 3:
                System.out.printf("%d %d %d%n", meio, maior, menor);
                break;
            default:
                System.out.println("Opção inválida");
                break;
        }

        scanner.close();
    }
}
