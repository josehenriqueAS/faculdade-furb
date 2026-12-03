import java.util.Scanner;

public class Uni6Exe04 {
    private Scanner sc = new Scanner(System.in);
    int tamanho= 10;
    private int[] valores1= new int[tamanho];
    private int[] valores2= new int[tamanho];
    private int[] valores3= new int[tamanho];
    private void Uni6Exe04() {

    }

    private void lerValores(){
        for(int i=0; i<tamanho;i++){
            System.out.println("Digite um valor para primeiro vetor");
            valores1 [i]=sc.nextInt();
            System.out.println("Digite um valor para o segundo vetor");
            valores2[i]= sc.nextInt();
        }
    }
    private void somarValores(){
        for(int i=0; i<tamanho; i++){
            valores3[i]= valores1[i]+ valores2[i];
            
        }
       
        
    }
    private void escreverValores(){
        for (int i=0; i<tamanho; i++){
          System.out.println(
    "Posição " + i +
    ": vetor1 = " + valores1[i] +
    ", vetor2 = " + valores2[i] +
    ", soma = " + valores3[i]
);
        }
    }
    public static void main(String[] args) {
        Uni6Exe04 uni04 = new Uni6Exe04();
        uni04.lerValores();
        uni04.somarValores();
        uni04.escreverValores();
    }
}
