public class Uni5Exe22 {
    public static void main(String[] args) {
        double salario=2000;
        double aumento=0.015;
        int ano=1995;

        while (ano <=2026) {
            salario = salario + (salario*aumento);
            aumento*=2;
            ano++;

        }
        System.out.printf("Em 2026 o salário é: R$%.2f\n", salario);

    }        
}      
