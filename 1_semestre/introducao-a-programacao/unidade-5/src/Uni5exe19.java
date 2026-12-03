import java.util.Scanner;

public class Uni5exe19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n=1, valorDaCompra=0, totalRecebido=0,desconto20=0, desconto15=0;
        double total20=0, total15=0;

       while (n>0) {
        System.out.println("Digite o valor da compra");
        valorDaCompra = sc.nextDouble();

        if (valorDaCompra==0) {
            break;
        }

        if (valorDaCompra >500) {
            total20= valorDaCompra * 0.8f;
            totalRecebido += total20;
            System.out.printf("Valor a pagar: R$%.2f\n", total20);
            
        }
        if (valorDaCompra<=500) {
            total15= valorDaCompra * 0.85f;
            totalRecebido +=total15;
            System.out.printf("Valor a pagar:R$%.2f\n", total15);
        }

       }
       System.out.printf("total recebido: R$%.2f", totalRecebido);

    }
}
