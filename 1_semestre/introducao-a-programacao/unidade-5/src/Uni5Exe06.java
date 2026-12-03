import java.util.Scanner;

public class Uni5Exe06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double altura=0,n, contador=0, soma=0, media=0;

        for(int i = 1; i<=20; i++ ){

            System.out.println("Digite  a altura");

            altura = sc.nextDouble();
           
            if (altura !=0) {
                soma+=altura;
                contador++;
             
                
        }
        media = soma / contador;


        
    }
    System.out.println(media);
}
}
