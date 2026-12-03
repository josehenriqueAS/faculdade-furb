import java.util.Scanner;

public class Uni4Exe21 {
    private float massa, altura, imc;

    public Uni4Exe21(float massa, float altura, float imc) {
        this.massa = massa;
        this.altura = altura;
        this.imc = imc;
    }

    public float CalcularIMC() {
        imc = massa / (altura * altura);
        return imc;
    }

    public String ObterClassificacao() {
        float imc = CalcularIMC();
        if (imc < 18.5) return "Magreza";
        else if (18.5 <= imc && imc < 25) return "Normal";
        else if (25 <= imc && imc < 30) return "Sobrepeso";
        else if (30 <= imc && imc < 35) return "Obesidade grau I";
        else if (35 <= imc && imc < 40) return "Obesidade grau II";
        else return "Obesidade grau III";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a massa em kg: ");
        float massa = sc.nextFloat();
        System.out.println("Digite a altura em metros: ");
        float altura = sc.nextFloat();
        Uni4Exe21 uni4Exe21 = new Uni4Exe21(massa, altura, 0);
        System.out.printf("IMC: %.2f\n", uni4Exe21.CalcularIMC());
        String classificacao = uni4Exe21.ObterClassificacao();
        System.out.printf("Classificação: %s\n", classificacao);

        sc.close();
    }
}

