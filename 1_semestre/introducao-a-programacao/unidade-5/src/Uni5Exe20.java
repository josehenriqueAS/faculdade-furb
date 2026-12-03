import java.util.Scanner;

public class Uni5Exe20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double tempo=0,segundos,minutos;

        System.out.println("Digite o peso em kg do material");
        double massa = sc.nextDouble();
        double massaConvertido = massa*1000;


        while (massa>0.5f) {
            massaConvertido /=2;
            tempo+=50;
            if (massa<=0.5) {
                break;
            }
        }
       minutos = tempo/60;
       segundos= tempo%60;

       System.out.println("Massa inicial:" + massa);
       System.out.println("Massa final"+massaConvertido );
       System.out.println("Tempo:"+ minutos+ " :"+ segundos);
    }
}
