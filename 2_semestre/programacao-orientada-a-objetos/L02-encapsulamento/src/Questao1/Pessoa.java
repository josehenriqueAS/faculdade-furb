package Questao1;

public class Pessoa {

    private double altura;
    private double peso;
    private String nome;

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double calcularImc() {

        double p = peso;
        double h = Math.pow(altura, 2);

        return p / h;
    }
}