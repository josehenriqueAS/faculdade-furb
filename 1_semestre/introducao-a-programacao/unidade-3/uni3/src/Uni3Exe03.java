import java.util.Scanner;

public class Uni3Exe03 {
    private float precoDaGasolina;
    private float valorPago;

    public Uni3Exe03 (float preco, float valor) {
    this.precoDaGasolina = preco;
    this.valorPago = valor;

    }
    public float valorPagoPorLitro(){
        return this.valorPago / precoDaGasolina;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira o preço da gasolina");
        float preco = sc.nextFloat();
        System.out.println("Insira o valor pago");
        float valor = sc.nextFloat();
        Uni3Exe03 posto = new Uni3Exe03(preco, valor);
        System.out.printf("O valor pago por litro é R$%.2f\n", posto.valorPagoPorLitro());
        sc.close();
    }
}