import java.util.Scanner;

public class Uni5Exe08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double soma=0, media=0,n, numero, menorNegativo=0, contador=0;
        boolean temnegativo= false;

        System.out.println("Quantidade de numeros");
        n= sc.nextDouble();


        for(int i =1; i<=n; i++){
            System.out.println("Digite um numero");
            numero = sc.nextDouble();

            if(numero<0){
                
             menorNegativo= numero; 
             contador++;   
            }
            if (numero>0) {
                soma +=numero;
                contador++;   
            }
            

        }

    

        if (contador>0) {
             media =  soma/contador;}

        

        
        System.out.println("media: "+ media);
        System.out.println("Menor negativo: " + menorNegativo);
        
    }
}
