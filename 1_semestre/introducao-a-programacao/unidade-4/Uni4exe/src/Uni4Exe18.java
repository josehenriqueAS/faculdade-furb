import java.util.Scanner;

public class Uni4Exe18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o dia do vencimento: ");
        int diaVencimento = sc.nextInt();
        System.out.println("Digite o dia do pagamento: ");
        int diaPagamento = sc.nextInt();
        System.out.println("Digite o valor da prestação: ");
        float valorPrestacao = sc.nextFloat();

        if (diaPagamento <= diaVencimento) {
            float valorComDesconto = valorPrestacao * 0.9f;
            System.out.println("Pagamento em dia. Valor com 10% de desconto: " + valorComDesconto);
        } else if (diaPagamento <= diaVencimento + 5) {
            System.out.println("Pagamento atrasado, sem desconto. Valor a pagar: " + valorPrestacao);
        } else {
            int diasAtraso = diaPagamento - diaVencimento;
            float multa = valorPrestacao * 0.02f * diasAtraso;
            float total = valorPrestacao + multa;
            System.out.println("Pagamento atrasado mais de 5 dias. Dias de atraso: " + diasAtraso);
            System.out.println("Multa de 2% por dia: " + multa);
            System.out.println("Valor total a pagar: " + total);
        }

        sc.close();
    }
}
