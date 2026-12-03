import java.util.Scanner;

public class Uni5Exe02 {
    public static void main(String[] args) {
        int totalPar = 0;
        int totalImpar= 0;
        for ( int i=1; i<=100; i++){
            //checar se i é par
            if(i%2==0){
                //se for par soma com o trotal par
                totalPar +=i;
                
            }else{
                 //se for par soma com o trotal par

                totalImpar += i;
            }


    
        }
        System.out.println("Soma dos numeros pares: " + totalPar);
        System.out.println("Soma dos numeros impares: " + totalImpar);
   
                
        
        }
    }
        
    

