import java.util.Scanner;

public class Uni3Exe04 {
    private float 
    nota1, nota2, nota3;

    public Uni3Exe04 (float nota1, float nota2, float nota3){
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    
    }public float calcularMedia(){
        return (nota1 * 5 + nota2 * 3 + nota3 * 2) / 10;
    }public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira a primeira nota");
        float nota1 = sc.nextFloat();
        System.out.println("Insira a segunda nota");
        float nota2 = sc.nextFloat();
        System.out.println("Insira a terceira nota");
        float nota3 = sc.nextFloat();
        Uni3Exe04 aluno = new Uni3Exe04(nota1, nota2, nota3);
        System.out.println("A média do aluno é: " + aluno.calcularMedia());
        sc.close();

    }

}
