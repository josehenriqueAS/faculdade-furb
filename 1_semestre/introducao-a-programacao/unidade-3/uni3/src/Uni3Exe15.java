import java.util.Scanner;

public class Uni3Exe15 {
    private int numero;

    public Uni3Exe15(int numero) {
        this.numero = numero;
    }

    public int Centenas() {
        return numero / 100;
    }

    public int Dezenas() {
        return (numero % 100) / 10;
    }

    public int Unidades() {
        return numero % 10;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro (até 3 dígitos): ");
        int numero = sc.nextInt();

        Uni3Exe15 num = new Uni3Exe15(numero);

        System.out.printf("%d centena(s)  %d dezena(s) %d unidade(s)%n",
        num.Centenas(), num.Dezenas(), num.Unidades());

        sc.close();
    }
}
