import java.util.Scanner;

public class Uni6Exe02 {
    private Scanner sc = new Scanner(System.in);
    int posicao= 12;
    double soma=0;
    double media=0;
    private Double[] valores = new Double[posicao];


    private void Uni6Exe02(){

    }

    private void lerValores(){
        for(int i=0; i<posicao; i++){
            System.out.println("Digite um valor");
            valores[i]= sc.nextDouble();
        }
    }
    private void calcularMedia(){
        for(int i=0; i<posicao; i++){
            soma +=valores[i];
        }
         media=soma/posicao;
    }
    private void informarMaioresMedia(){
        for (int i=0; i<posicao;i++) {
            if (valores[i] > media) {
                System.out.println("valor acima da media: " + valores[i]);
            }
        }
    }
    public static void main(String[] args) {
        Uni6Exe02 uni02 = new Uni6Exe02();
        uni02.lerValores();
        uni02.calcularMedia();
        uni02.informarMaioresMedia();
    }

    
}