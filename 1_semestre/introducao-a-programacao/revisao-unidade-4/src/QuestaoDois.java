import java.util.Scanner;

public class QuestaoDois {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      
        int codigoProduto;
        double quantidade, preco = 0, total;

        System.out.println("Digite o código do produto");
        codigoProduto = sc.nextInt();

        if (codigoProduto == 1) {
            preco = 50;
        }else if (codigoProduto == 2) {
            preco = 100;    
        }else if (codigoProduto == 3){
            preco = 200;
        }else {
            System.out.println("Código inválido");
        }

        System.out.println("Digite a quantidade");
        quantidade = sc.nextDouble();
        total = quantidade * preco;

        if (quantidade >= 10) {
           
            total = total * 0.9;

    

        }
        System.out.println("preco a pagar: R$" + total);
        sc.close();

    }
}
