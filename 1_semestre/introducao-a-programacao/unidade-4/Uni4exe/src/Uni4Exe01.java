import java.util.Scanner;

public class Uni4Exe01 {

    private int horasTrabalhadas;
    private double valorHora;

    public Uni4Exe01(int horasTrabalhadas, double valorHora) {
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorHora = valorHora;
    }

    public double calcularHorasNormais() {
        int horasNormais = Math.min(horasTrabalhadas, 160);
        return horasNormais * valorHora;
    }

    public double calcularHorasExtra() {
        if (horasTrabalhadas > 160) {
            int horasExtras = horasTrabalhadas - 160;
            return horasExtras * (valorHora * 1.5);
        } else {
            return 0;
        }
    }

    public double calcularSalarioTotal() {
        return calcularHorasNormais() + calcularHorasExtra();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor da hora:");
        double valorHora = sc.nextDouble();

        System.out.println("Digite a quantidade de horas trabalhadas:");
        int horasTrabalhadas = sc.nextInt();

        Uni4Exe01 uni = new Uni4Exe01(horasTrabalhadas, valorHora);

        System.out.printf("O salário é: %.2f\n", uni.calcularSalarioTotal());

        sc.close();
    }
}
        
    
        

    

        
    
    
    


    
