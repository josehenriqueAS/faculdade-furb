import java.util.Scanner;

public class Uni3Exe12 {
    private String nome;
    private float horasTrabalhadas;
    private int dependentes;

    public Uni3Exe12(String nome, float horasTrabalhadas, int dependentes) {
        this.nome = nome;
        this.horasTrabalhadas = horasTrabalhadas;
        this.dependentes = dependentes;
    }

    public float calcularSalarioTrabalho() {
        return horasTrabalhadas * 10.0f;
    }

    public float calcularSalarioFamilia() {
        return dependentes * 60.0f;
    }

    public float calcularSalarioBruto() {
        return calcularSalarioTrabalho() + calcularSalarioFamilia();
    }

    public float calcularINSS() {
        return calcularSalarioTrabalho() * 0.085f;
    }

    public float calcularIR() {
        return calcularSalarioTrabalho() * 0.05f;
    }

    public float calcularSalarioLiquido() {
        return calcularSalarioBruto() - calcularINSS() - calcularIR();
    }

    public String getNome() {
        return nome;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Insira o nome do funcionário:");
        String nome = sc.nextLine();
        
        System.out.println("Insira o número de horas trabalhadas mensais:");
        float horasTrabalhadas = sc.nextFloat();
        
        System.out.println("Insira o número de dependentes:");
        int dependentes = sc.nextInt();
        
        Uni3Exe12 funcionario = new Uni3Exe12(nome, horasTrabalhadas, dependentes);
        
        System.out.printf("Nome: %s\n", funcionario.getNome());
        System.out.printf("Salário Bruto: R$%.2f\n", funcionario.calcularSalarioBruto());
        System.out.printf("Salário Líquido: R$%.2f\n", funcionario.calcularSalarioLiquido());
        
        sc.close();
    }
}
