import java.util.Scanner;

public class Questao3 {
    public static void main(String[] args) {
     Scanner sc = new Scanner (System.in);
     float valorCompra;
     float  taxaServico, descontoVip, descontoComum;
     int cliente;

     System.out.println("Cliente vip- 1 ou comum - 2 ?");
     cliente = sc.nextInt();
     System.out.println("Valor da compra?");
     valorCompra = sc.nextFloat();

     float desconto = valorCompra * 0.9f;
     taxaServico = (valorCompra + (valorCompra * 0.10f));

     if (cliente == 1 && valorCompra >= 100) {
        System.out.println("Valor total: R$" + taxaServico);
   
     }else if (cliente == 1 && valorCompra <= 100) {
       System.out.println("Valor total: R$" + desconto);
        
        }else {
        System.out.println("Valor total: R$" + taxaServico);
     }

     


    }
}
