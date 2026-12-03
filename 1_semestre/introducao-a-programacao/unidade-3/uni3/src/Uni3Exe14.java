import java.util.Scanner;

public class Uni3Exe14 {
    private double distancia;
    private double tempo;
    private double kmPorLitro = 12.0;

    public Uni3Exe14(double distancia, double tempo) {
        this.distancia = distancia;
        this.tempo = tempo;
    }

    public double calcularVelocidadeMedia() {
        return distancia / tempo;
    }

    public double calcularCombustivel() {
        return distancia / kmPorLitro;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a distância percorrida (em km): ");
        double distancia = sc.nextDouble();

        System.out.print("Digite o tempo gasto (em horas): ");
        double tempo = sc.nextDouble();

        Uni3Exe14 viagem = new Uni3Exe14(distancia, tempo);

        System.out.printf("Velocidade média: %.2f km/h%n", viagem.calcularVelocidadeMedia());
        System.out.printf("Quantidade de combustível gasto: %.2f litros%n", viagem.calcularCombustivel());

        sc.close();
    }
}
