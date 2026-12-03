import java.util.Scanner;

public class Uni3Exe08 {
    private float valorDolar;
    public Uni3Exe08 (float valorDolar){
        this.valorDolar = valorDolar;
    }public float conversaoDolarParaReal (float valorDolar){
        return valorDolar * 5.65f;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Insira o valor em dólar: ");
        float valorDolar = sc.nextFloat();
        Uni3Exe08 conversor = new Uni3Exe08(valorDolar);
        System.out.printf("O valor em reais é: R$%.2f\n", conversor.conversaoDolarParaReal(valorDolar));
        sc.close();
    }
}
