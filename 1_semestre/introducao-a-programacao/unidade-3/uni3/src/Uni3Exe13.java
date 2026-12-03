import java.util.Scanner;

public class Uni3Exe13 {
    private double comprimento;
    private double altura;
    private double precoAzulejo = 12.50;
    private int azulejosPorMetroQuadrado = 9;

    public Uni3Exe13(double comprimento, double altura) {
        this.comprimento = comprimento;
        this.altura = altura;
    }

    public double calcularArea() {
        return comprimento * altura;
    }

    public double calcularQuantidadeAzulejos() {
        return calcularArea() * azulejosPorMetroQuadrado;
    }

    public double calcularCusto() {
        return calcularQuantidadeAzulejos() * precoAzulejo;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o comprimento da parede: ");
        double comprimento = sc.nextDouble();

        System.out.print("Digite a altura da parede: ");
        double altura = sc.nextDouble();

        Uni3Exe13 parede = new Uni3Exe13(comprimento, altura);

        System.out.printf("Valor gasto com a compra de azulejos: R$ %.2f%n", parede.calcularCusto());

        sc.close();
    }
}
