package Questao1;

import java.util.Locale;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Pessoa[] pessoas = new Pessoa[3];

        for (int i = 0; i < 3; i++) {

            pessoas[i] = new Pessoa();

            System.out.println("Digite o seu nome");
            pessoas[i].setNome(sc.nextLine());

            System.out.println("Digite seu peso");
            pessoas[i].setPeso(sc.nextDouble());

            System.out.println("Digite a altura");
            pessoas[i].setAltura(sc.nextDouble());

            sc.nextLine();
        }

        for (int i = 2; i >= 0; i--) {

            System.out.println();

            System.out.println("Nome: " + pessoas[i].getNome());

            System.out.println("Peso: " + pessoas[i].getPeso());

            System.out.println("Altura: " + pessoas[i].getAltura());

            System.out.printf("IMC: %.2f%n",
                    pessoas[i].calcularImc());

            System.out.println();
        }

        sc.close();
    }
}