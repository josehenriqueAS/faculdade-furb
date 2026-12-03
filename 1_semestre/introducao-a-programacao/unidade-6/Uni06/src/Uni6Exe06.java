import java.util.Scanner;

public class Uni6Exe06 {
    private Scanner sc = new Scanner(System.in);
    private int tamanhoN;
    private Double[] n;
  

    private Uni6Exe06(){

    }
    private void lerValores(){
        System.out.println("Digite o tamanho do vetor");
        tamanhoN = sc.nextInt();

        n = new Double[tamanhoN];

        for(int i=0; i<tamanhoN; i++){
            System.out.println("Digite um numero para popular o vetor");
            n[i]=sc.nextDouble(); 

        }
       
    }  

    private void retornarValor(){
        System.out.println("Digite um numero para verificar se está no vetor"); 
        Double verificar = sc.nextDouble();

        boolean encontrou = false;
        for(int i =0; i <tamanhoN;i++){
            if (n[i].equals(verificar)) {
            System.out.println("O valor está contido no vetor na posição "+ i);
            encontrou=true;
                }
           
            }
            
          if (!encontrou) {
                System.out.println("O valor digitado não está no vetor"); 
                encontrou=false; 
        }
    }
        
    
    public static void main(String[] args) {
        Uni6Exe06 uni06 = new Uni6Exe06();
        uni06.lerValores();
        uni06.retornarValor();
    }

    
}