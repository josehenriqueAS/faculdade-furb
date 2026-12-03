import java.util.Scanner;

public class Uni3Exe09 {
    private float raio, altura;

    public Uni3Exe09(float raio, float altura) {
        this.raio = raio;
        this.altura = altura;
    }public float calcularVolume(){
        return (float) (Math.PI * Math.pow(raio, 2) * altura);
} public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Insira o raio da lata");
    float raio = sc.nextFloat();
    System.out.println("Insira a altura da lata");
    float altura = sc.nextFloat();
    Uni3Exe09 lata = new Uni3Exe09(raio, altura);
    System.out.printf("O volume da lata é: %.2f\n", lata.calcularVolume());
    sc.close();

}
}
