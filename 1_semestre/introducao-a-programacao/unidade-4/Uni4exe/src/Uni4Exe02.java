import java.util.Scanner;

public class Uni4Exe02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um valor");
        double valor = sc.nextDouble();
        if (valor % 2 == 0) {
            System.out.println("Número par");
            
        }else{
            System.out.println("Número Ímpar");
        }
        sc.close();
        
            
        
    }
   

}
