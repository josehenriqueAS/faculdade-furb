import java.util.Scanner;

public class Uni6Exe03 {
    private Scanner sc = new Scanner(System.in);
    int tamanho = 12;
    private Double[] valores = new Double[tamanho];

    public void Uni6Exe03() {

    }

    private void lerValores() {
        for (int i = 0; i < tamanho; i++) {
            System.out.println("Digite um valor");
            valores[i] = sc.nextDouble();
        }
    }

    private void calcularValores() {
        for (int i = 0; i < tamanho; i++) {
            if (i % 2 == 0) {
                valores[i] *= 1.02;
            } else {
                valores[i] *= 1.05;
            }
        }
    }

    private void escreverValores() {
        for (int i = 0; i < tamanho; i++) {
            System.out.printf(
                    "Valores da posição %d atualizado: %.2f%n",
                    i,
                    valores[i]);
        }
    }

    public static void main(String[] args) {
        Uni6Exe03 uni03 = new Uni6Exe03();
        uni03.lerValores();
        uni03.calcularValores();
        uni03.escreverValores();

    }

}
