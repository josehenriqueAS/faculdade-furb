package Questao1;
import java.util.Locale;

public class App {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Pessoa pessoa = new Pessoa();
        pessoa.peso = 78;
        pessoa.altura = 1.75;
        System.out.printf("IMC: %.2f%n",pessoa.calcularImc());
        
    }
}
