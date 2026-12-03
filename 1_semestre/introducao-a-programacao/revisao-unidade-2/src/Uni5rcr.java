import java.util.Scanner;

public class Uni5rcr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for(int i= 1; i<=20; i++){
             System.out.println("Digite um numero");
             int numero = sc.nextInt();

             if(numero%2==0){
                System.out.println("O numero "+ numero+ " é um numero par");
             }
             else{
                System.out.println("Numero "+ numero+ "è impar");
             }

        }
    }
}
