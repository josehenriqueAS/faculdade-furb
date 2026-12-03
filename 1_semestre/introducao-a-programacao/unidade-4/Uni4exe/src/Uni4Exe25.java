import java.util.Scanner;

public class Uni4Exe25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        double valor1 = sc.nextDouble();

        System.out.print("Digite o segundo valor: ");
        double valor2 = sc.nextDouble();

        System.out.println("Escolha uma opção:");
        System.out.println("1 - Soma de dois números");
        System.out.println("2 - Diferença entre dois números");
        System.out.println("3 - Produto entre dois números");
        System.out.println("4 - Divisão entre dois números");
        System.out.print("Opção: ");
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                System.out.printf("Resultado: %.2f%n", valor1 + valor2);
                break;
            case 2:
                System.out.printf("Resultado: %.2f%n", valor1 - valor2);
                break;
            case 3:
                System.out.printf("Resultado: %.2f%n", valor1 * valor2);
                break;
            case 4:
                if (valor2 == 0) {
                    System.out.println("Erro: denominador não pode ser zero.");
                } else {
                    System.out.printf("Resultado: %.2f%n", valor1 / valor2);
                }
                break;
            default:
                System.out.println("Opção inválida");
                break;
        }

        sc.close();
    }
}
