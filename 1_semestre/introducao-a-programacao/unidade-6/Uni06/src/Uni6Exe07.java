import java.util.Scanner;

public class Uni6Exe07 {
    private Scanner sc = new Scanner(System.in);
    int posicoes=0;
    private int[]vetorOriginal;
    private int[]vetorOrdenado;

    private Uni6Exe07(){

    }
    private void inserirValores(){
        System.out.println("Digite quantas posições terá o vetor");
        posicoes=sc.nextInt();
        vetorOriginal= new int[posicoes];
        vetorOrdenado= new int[posicoes];
        if (posicoes>=1 && posicoes<=20) {

            for(int i=0; i<posicoes; i++){
                System.out.println("Digite um numero para popular o vetor");
                int numero= sc.nextInt();
                vetorOriginal[i]=numero;
                vetorOrdenado[i]=numero;
                }
        }
        else{
            System.out.println("Valor inválido, digite de 1 até 20 para o tamanho do vetor");
        } 
    }
    private void ordernarValores(){
       int temp=0;
        for(int i=0; i<posicoes -1; i++){
            for(int j=0; j<posicoes -1;j++){
                if (vetorOrdenado[j]>vetorOrdenado[j+1]) {
                    temp = vetorOrdenado[j];
                    vetorOrdenado[j]= vetorOrdenado[j+1];
                    vetorOrdenado[j+1]= temp;

                    
                }
            }

        }
    }
   private void informarValores() {
   if (posicoes>=1 && posicoes<=20) {
    
   System.out.print("Vetor original: ");

    for (int i = 0; i < posicoes; i++) {
        System.out.print("[" + vetorOriginal[i] + "]");
    }

    System.out.println();
    System.out.print("Vetor ordenado: ");
    for(int i=0; i<posicoes; i++){
        System.out.print("["+vetorOrdenado[i]+ "]");

     }
    }
   } 
   public static void main(String[] args) {
    Uni6Exe07 uni07 = new Uni6Exe07();
    uni07.inserirValores();
    uni07.ordernarValores();
    uni07.informarValores();
   }
}
