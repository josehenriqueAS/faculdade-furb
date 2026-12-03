import java.util.Scanner;

public class Uni2Exe06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int codigoFuncionario, horasTrabalhadas, valorHora;
        double salario;

        System.out.println("Numero do funcionário");
        codigoFuncionario = sc.nextInt();
        System.out.println("Numero de horas trabalhadas");
        horasTrabalhadas = sc.nextInt();
        System.out.println("Valor da hora");
        valorHora = sc.nextInt();

        salario = horasTrabalhadas * valorHora;

        System.out.printf("O salario total do funcionario %d é: R$ %.2f",codigoFuncionario, salario );
    
        sc.close();
    }
}
