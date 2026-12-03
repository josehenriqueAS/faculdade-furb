import java.util.Scanner;

public class Uni4Exe26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha uma opção:");
        System.out.println("T - calcular a área de um triângulo");
        System.out.println("Q - calcular a área de um quadrado");
        System.out.println("R - calcular a área de um retângulo");
        System.out.println("C - calcular a área de um círculo");
        System.out.print("Opção: ");
        char opcao = sc.next().toUpperCase().charAt(0);

        switch (opcao) {
            case 'T':
                System.out.print("Digite a base do triângulo: ");
                double baseTri = sc.nextDouble();
                System.out.print("Digite a altura do triângulo: ");
                double alturaTri = sc.nextDouble();
                System.out.printf("Área do triângulo: %.2f%n", (baseTri * alturaTri) / 2);
                break;
            case 'Q':
                System.out.print("Digite o lado do quadrado: ");
                double lado = sc.nextDouble();
                System.out.printf("Área do quadrado: %.2f%n", lado * lado);
                break;
            case 'R':
                System.out.print("Digite a base do retângulo: ");
                double baseRet = sc.nextDouble();
                System.out.print("Digite a altura do retângulo: ");
                double alturaRet = sc.nextDouble();
                System.out.printf("Área do retângulo: %.2f%n", baseRet * alturaRet);
                break;
            case 'C':
                System.out.print("Digite o raio do círculo: ");
                double raio = sc.nextDouble();
                System.out.printf("Área do círculo: %.2f%n", Math.PI * raio * raio);
                break;
            default:
                System.out.println("Opção inválida");
                break;
        }

        sc.close();
    }
}
