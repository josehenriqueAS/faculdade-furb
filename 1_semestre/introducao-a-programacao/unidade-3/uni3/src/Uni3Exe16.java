import java.util.Scanner;

public class Uni3Exe16 {
    private int valorCompra;
    private int valorPago;

    public Uni3Exe16(int valorCompra, int valorPago) {
        this.valorCompra = valorCompra;
        this.valorPago = valorPago;
    }

    public void calcularTroco() {
        int troco = valorPago - valorCompra;

        int notas100 = troco / 100;
        int resto = troco % 100;

        int notas10 = resto / 10;
        resto = resto % 10;

        int notas1 = resto;

        int totalNotas = notas100 + notas10 + notas1;

        System.out.println("O número mínimo de notas de troco é: " + totalNotas);
        System.out.println("Quantidade de notas de 100 necessárias é: " + notas100);
        System.out.println("Quantidade de notas de 10 necessárias é: " + notas10);
        System.out.println("Quantidade de notas de 1 necessárias é: " + notas1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Valor da compra: ");
        int compra = input.nextInt();

        System.out.print("Valor pago: ");
        int pago = input.nextInt();

        Uni3Exe16 caixa = new Uni3Exe16(compra, pago);
        caixa.calcularTroco();

        input.close();
    }
}


