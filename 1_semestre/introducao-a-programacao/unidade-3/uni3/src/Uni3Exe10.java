import java.util.Scanner;

public class Uni3Exe10 {
    private float catetoOposto, catetoAdjacente;
    
    public Uni3Exe10(float catetoOposto, float catetoAdjacente) {
        this.catetoOposto = catetoOposto;
        this.catetoAdjacente = catetoAdjacente;
    }
    
    public float calcularHipotenusa() {
        return (float) Math.sqrt(Math.pow(catetoOposto, 2) + Math.pow(catetoAdjacente, 2));
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira o valor do cateto oposto");
        float catetoOposto = sc.nextFloat();
        System.out.println("Insira o valor do cateto adjacente");
        float catetoAdjacente = sc.nextFloat();
        Uni3Exe10 triangulo = new Uni3Exe10(catetoOposto, catetoAdjacente);
        System.out.printf("O valor da hipotenusa é: %.2f\n", triangulo.calcularHipotenusa());
        sc.close();
    }
}

