import java.util.Scanner;

public class Uni3Exe05 {
    private int frango;
    private float identificador, anelAlimento;

    public Uni3Exe05 (int frango, float identificador, float anelAlimento){
        this.frango = frango;
        this.identificador = identificador;
        this.anelAlimento = anelAlimento;
    
    }
    public float calcularGastos() {
        return (frango * (identificador + anelAlimento));


    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira a quantidade de frangos");
        int frango = sc.nextInt();
        float identificador = 4;
        float anelAlimento = 2 * 3.50f;

        Uni3Exe05 uni = new Uni3Exe05 (frango, identificador, anelAlimento);
        System.out.printf("O gasto total para marcar é %d R$%.2f%n", frango, uni.calcularGastos());

        sc.close();

    
    }
    
}
