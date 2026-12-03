import java.util.Scanner;

public class Uni5Exe31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int divisor = 2;
        String resposta = "";

        do {
            System.out.println("Digite um numero");
            numero = sc.nextInt();
            // reseta para o proximo numero
            divisor = 2;

            while (numero > 1) {
                if (numero % divisor == 0) {
                    System.out.println(numero + "--> " + divisor);

                    numero = numero / divisor;

                } else {
                    divisor++;
                }
            }
            System.out.println("1");
            System.out.println("Deseja digitar mais um numero? S (sim) ou N (não)");
            resposta = sc.next();

        } while (resposta.equalsIgnoreCase("s"));

    }
}
