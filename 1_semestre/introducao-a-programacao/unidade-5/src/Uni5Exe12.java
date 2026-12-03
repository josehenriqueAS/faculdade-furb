import java.util.Scanner;

public class Uni5Exe12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero=1;
        System.out.println("Digite a quantidade de numeros de linhas que você quer no triângulo de Floyd");
        int linhas = sc.nextInt();

            //aqui é a base onde o triangulo vai ser construido, quantidade de linhas
        for (int i=1; i<=linhas ;i++){
              
            for(int posicao=1; posicao<=i; posicao++){
            
                System.out.print(numero + " ");
                numero++;
            }
             System.out.println();
        }
       
    }
}
