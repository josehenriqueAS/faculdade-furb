import java.util.Scanner;

public class Uni5Exe29 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int valor;
        int nota20, nota10, nota5, nota2, nota1;
        int resto;
        String resposta;

        do {

            System.out.print("Digite o valor: ");
            valor = sc.nextInt();

            // notas de 20
            nota20 = valor / 20;
            resto = valor % 20;

            // notas de 10
            nota10 = resto / 10;
            resto = resto % 10;

            // notas de 5
            nota5 = resto / 5;
            resto = resto % 5;

            // notas de 2
            nota2 = resto / 2;
            resto = resto % 2;

            // notas de 1
            nota1 = resto;

            System.out.println("Notas de 20: " + nota20);
            System.out.println("Notas de 10: " + nota10);
            System.out.println("Notas de 5: " + nota5);
            System.out.println("Notas de 2: " + nota2);
            System.out.println("Notas de 1: " + nota1);

            System.out.print("Deseja repetir? (s/n): ");
            resposta = sc.next();

        } while (resposta.equalsIgnoreCase("s"));

        sc.close();
    }
}