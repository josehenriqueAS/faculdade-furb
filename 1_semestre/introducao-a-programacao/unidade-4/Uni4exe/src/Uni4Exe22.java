import java.util.Scanner;

public class Uni4Exe22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número de 1 a 3: ");
        int numero = sc.nextInt();
        switch (numero) {
            case 1:
                System.out.println("Bacharel em Ciência da Computação");
                break;
                case 2:
                System.out.println("Licenciado em Computação");
                break;
                case 3:
                System.out.println("Bacharel em Sistemas de Informação");
                break;
            default:
                System.out.println("Opção inválida");
                break;

        } sc.close();
    }
}
