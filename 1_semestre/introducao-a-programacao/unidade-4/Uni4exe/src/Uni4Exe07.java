import java.util.Scanner;

public class Uni4Exe07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o peso da carta");
        float peso = sc.nextFloat();
        float valorPagar = 0;

        if (peso <= 50) {
            valorPagar = 0.45f;
            System.out.println("Custo do selo R$: " + valorPagar);
        
        }else {
            float pesoExcedido = peso -50;
            float qtAdicional = (pesoExcedido / 20) + 1;
            float valoraPagar = 0.45f +0.45f * qtAdicional;

            System.out.println("Custo do selo R$: " + valoraPagar);
        } sc.close();
    }
}
