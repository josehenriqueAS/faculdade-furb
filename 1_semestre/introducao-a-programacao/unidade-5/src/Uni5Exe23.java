import java.util.Scanner;

public class Uni5Exe23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char resposta;

        do{
        String nome=" ";
        int n;
        double preco;
        int quantidade;
        double totalVendas=0;
        double salario;

            
            System.out.println("Digite o nome do funcionario");
            nome= sc.next();
            System.out.println("Digite a quantidade vendida");
            n = sc.nextInt();
            totalVendas = 0;
          for(int i =1; i <=n; i++){
    
            System.out.println("Produto "+i);
            System.out.println("Preço do produto: ");
            preco = sc.nextDouble();
            System.out.println("Quantidade vendida: ");
            quantidade = sc.nextInt();
            totalVendas = totalVendas + (preco*quantidade);

          }
          salario = totalVendas * 0.30;
          System.out.println("vendedor "+ nome);
          System.out.println("Total de vendas: R$"+totalVendas);
          System.out.println("salario/comissão: "+salario);

          System.out.print("\nDeseja digitar outro vendedor?");
          resposta = sc.next().charAt(0);
    } while (resposta == 's'|| resposta =='S');
    sc.close();
}
}
