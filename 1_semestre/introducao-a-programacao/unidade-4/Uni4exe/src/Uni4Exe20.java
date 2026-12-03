import java.util.Scanner;

public class Uni4Exe20 {
    private float media;
    private float nota1, nota2, nota3, exercicio;

    public Uni4Exe20(float nota1, float media, float nota2, float nota3, float exercicio) {
        this.nota1 = nota1;
        this.media = media;
        this.nota2 = nota2;
        this.nota3 = nota3;
        this.exercicio = exercicio;

    }

    public float CalcularMedia() {
        media = (nota1 + nota2 + nota3 + exercicio) / 4;
        return media;
    }           

    public char ObterConceito() {
        float media = CalcularMedia();
        if (media >= 9.0) return 'A';
        else if (media >= 7.5) return 'B';
        else if (media >= 6.0) return 'C';
        else if (media >= 4.0) return 'D';
        else return 'E';
    } public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a primeira nota: ");
        float nota1 = sc.nextFloat();
        System.out.println("Digite a segunda nota: ");
        float nota2 = sc.nextFloat();
        System.out.println("Digite a terceira nota: ");
        float nota3 = sc.nextFloat();
        System.out.println("Digite a nota do exercício: ");
        float exercicio = sc.nextFloat();
        Uni4Exe20 uni4Exe20 = new Uni4Exe20(nota1, 0, nota2, nota3, exercicio);
        System.out.printf("Média: %.2f\n", uni4Exe20.CalcularMedia());
        char conceito = uni4Exe20.ObterConceito();
        System.out.printf("Conceito: %c\n", conceito);
        
        if (conceito == 'A' || conceito == 'B' || conceito == 'C') {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
        sc.close();
    }
}
