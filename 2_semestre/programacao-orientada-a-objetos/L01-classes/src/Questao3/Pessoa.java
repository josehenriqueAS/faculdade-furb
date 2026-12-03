package Questao3;

public class Pessoa {

    double altura;
    double peso;

    public double calcularImc() {
        double p = peso;
        double h = Math.pow(altura, 2);
        return p / h;
    }
}
