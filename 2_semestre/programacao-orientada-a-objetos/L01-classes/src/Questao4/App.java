package Questao4;

import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Pessoa pessoas[] = new Pessoa[3];

        for (int i = 0; i < 3; i++) {
            pessoas[i]= new Pessoa();

            System.out.println("Digite o seu nome");
            pessoas[i].nome = sc.nextLine();
            System.out.println("Digite seu peso");
            pessoas[i].peso = sc.nextDouble();
            System.out.println("Digite a altura");
            pessoas[i].altura = sc.nextDouble();

            sc.nextLine();
        }
        for (int i = 2; i >= 0; i--) {
            System.out.println();
            System.out.println("Nome: " + pessoas[i].nome);
            System.out.println("Peso: " + pessoas[i].peso);
            System.out.println("Altura: " + pessoas[i].altura);

            System.out.printf("IMC: %.2f%n", pessoas[i].calcularImc());
            System.out.println();
        }

        sc.close();
    }
}
