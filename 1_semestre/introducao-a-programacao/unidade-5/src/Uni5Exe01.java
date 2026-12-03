import java.util.Scanner;

public class Uni5Exe01 {

    public static void main(String[] args) {
        //ler 20 numeros e informar se e par oui impar
        Scanner sc = new Scanner(System.in);

        for (int i =1 ; i<=20; i ++){

            System.out.println("Digite um numero");
            int numero = sc.nextInt();
            if(numero %2 ==0)
            
            {
                System.out.println("Par");
            }else{
                System.out.println("Impar");
            }
        }
    }
}