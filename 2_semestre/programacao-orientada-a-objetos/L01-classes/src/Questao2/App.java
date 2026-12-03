package Questao2;

import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Pessoa pessoa = new Pessoa();
        System.out.println("Digite a sua altura ");
        pessoa.altura = sc.nextDouble
        ();
        System.out.println("Digite seu peso");
        pessoa.peso = sc.nextDouble();

        double imc = pessoa.calcularImc();
        System.out.printf("IMC: %.2f%n", imc);
        sc.close();
    }
}
