import java.util.Scanner;

public class Uni5Exe07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        double numero, maior= Double.MIN_VALUE, menor= Double.MAX_VALUE;
        
        System.out.println("Digite a quantidade numeros");
        n = sc.nextInt();

        for(int i = 1; i<=n; i++){

            System.out.println("Digite um numero " + i);
            numero= sc. nextDouble();

            //verifica se é maior
            if(numero >maior){
                maior = numero;
            }else if( numero < menor){
                menor = numero;
            }
            

            
        }
    System.out.println("Maior numero:" + maior);
    System.out.println("Menor numero: " + menor);
    }
}
