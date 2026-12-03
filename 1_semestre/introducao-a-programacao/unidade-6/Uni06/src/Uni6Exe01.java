import java.util.Scanner;

public class Uni6Exe01 {
    private Scanner sc = new Scanner(System.in);
    int tamanho = 10;
    private int[] numero = new int[tamanho];

    private Uni6Exe01(){

    }
    private void lerNumeros(){
        for (int i =0; i<tamanho; i++){
        System.out.println("Digite um numero");
        numero[i]= sc.nextInt();

        }
    }
    private void escreverNumeros(){
        System.out.println("Ordem inversa dos números digitados abaixo: ");
           for(int i = numero.length -1; i>=0; i--){
            System.out.println(numero[i]);
           }
        
    }
    public static void main(String[] args) {
        Uni6Exe01 uni06 = new Uni6Exe01();
        uni06.lerNumeros();
        uni06.escreverNumeros();
    }  

}
