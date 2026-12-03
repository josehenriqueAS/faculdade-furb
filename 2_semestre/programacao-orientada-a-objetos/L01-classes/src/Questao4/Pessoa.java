package Questao4;

public class Pessoa {

    double altura;
    double peso;
    String nome;

    public double calcularImc() {
        double p = peso;
        double h = Math.pow(altura, 2);
        return p / h;
    }
}
