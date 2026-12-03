import java.util.Scanner;

public class Uni5exe24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double limiteDiario;
        double peso;
        double total;
        char resposta;

        System.out.println("Digite o limite diário para pesca em kg");
        limiteDiario = sc.nextDouble();

        total = 0;

        do {
            System.out.println("Digite o peso do peixe em gramas");
            peso = sc.nextDouble();
            total += peso / 1000;
            System.out.println("Peso total até agora: " + total + " kg");

            if (total > limiteDiario) {
                System.out.println("Limite diário excedido, será necessário aguardar 24h");
                break;
            }

            System.out.println("Deseja informar o peso de mais um peixe? (s/n)");
            resposta = sc.next().charAt(0);

        } while (resposta == 's' || resposta == 'S');
        sc.close();

    }
}
