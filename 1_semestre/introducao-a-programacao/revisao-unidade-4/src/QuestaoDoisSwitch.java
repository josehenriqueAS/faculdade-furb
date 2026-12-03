import java.util.Scanner;

public class QuestaoDoisSwitch {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      
        int codigoProduto;
        double quantidade, preco=0, total; // preco tem qe ser = 0 pra iniciar a vbariavel 

        System.out.println("Digite o código do produto");
        codigoProduto = sc.nextInt();
        System.out.println("Digite a quntidade");
        quantidade = sc.nextInt();
        
        
        switch (codigoProduto) {
            case 1:
                preco = 50;
                 
                break;
                case 2:
                    preco = 100;

                break;
                case 3:
                    preco = 200;

            default: 
            System.out.println("Codigo invalido");
                break;
                
            } 
            
        total = quantidade * preco;

        if (total >=10) {
            total = total * 0.9;
            System.out.println("valor a pagar: R$" + total);
            
        }sc.close();
}
}