package Questao3;

import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
       Locale.setDefault(Locale.US);
       Scanner sc = new Scanner(System.in);

      for(int i=0; i<3; i++) {

       Pessoa pessoa = new Pessoa();
       System.out.println("Digite seu peso");
       pessoa.peso = sc.nextDouble();
       System.out.println("Digite a altura");
       pessoa.altura = sc.nextDouble();

       System.out.printf("IMC: %.2f%n",  pessoa.calcularImc());

      }

     







       sc.close();
    }
}
