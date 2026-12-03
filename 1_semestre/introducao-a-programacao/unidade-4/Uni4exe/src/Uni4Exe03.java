import java.util.Scanner;

public class Uni4Exe03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o primeiro valor");
        int valorUm = sc.nextInt();
        System.out.println("Digite o segundo valor");
        int valorDois = sc.nextInt();
        
        if (valorUm > valorDois) {
            System.out.println("O número " + valorUm + " é maior que" + valorDois);
            
        }else {
            System.out.println("O número " + valorDois + " é maior que " + valorUm);

        }
        sc.close(); 
    }
}
