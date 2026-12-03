import java.util.Scanner;

public class Uni5Exe14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Double valorTotalCompra= (double)0;
        Double valorTotaldeVenda = (double)0;
        Double lucro= (double)0;
        Double vendaTotal= (double) 0;
        Double faixa1=(double) 0;
        Double faixa2=(double) 0;
        Double faixa3 = (double) 0;
        Double lucroToTal= (double) 0;

        for(int QtdMercadorias=1; QtdMercadorias<=20; QtdMercadorias++){
            System.out.println("Qual o preço da compra dessa mercadoria?");
            Double pC = sc.nextDouble();
            System.out.println("Digite o preço da venda da mercadoria");
            Double pV = sc.nextDouble();
            
             valorTotalCompra +=pC;
             valorTotaldeVenda +=pV;
             lucroToTal = valorTotaldeVenda - valorTotalCompra;
             lucro= (pV - pC) / pC * 100;

             if (lucro<10) {
                faixa1++;
             }
             else if (lucro>=10 && lucro<=20) {
                faixa2 ++;
             }
             else {
                faixa3 ++;
             }
             
        }
        System.out.println("Quantidade de mercadorias nas faixa 1 de lucro (menor que 10%): " + faixa1);
        System.out.println("Quantidade de mercadorias nas faixa 2 de lucro (entre 10% e 20%): " + faixa2);
        System.out.println("Quantidade de mercadorias nas faixa 3 de lucro (acima de 20%): " + faixa3);
        System.out.printf("Valor total de compra: R$ %.2f e valor total de venda: R$ %.2f", valorTotalCompra, valorTotaldeVenda);
        System.out.println();
        System.out.printf("Valor total do Lucro: R$ %.2f", lucroToTal);
        
    }
}
