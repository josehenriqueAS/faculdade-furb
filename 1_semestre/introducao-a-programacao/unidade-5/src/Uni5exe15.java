import java.util.Scanner;

public class Uni5exe15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nomeAluno= "";
        double nota1=0;
        double nota2=0;
        double soma =0;
        double media=0;
        
        while (!nomeAluno.equalsIgnoreCase("fim")) {
            System.out.println("Digite o nome do Aluno(a) ");
            nomeAluno = sc.nextLine();
            if (nomeAluno.equalsIgnoreCase("fim")) {
                break;
            }
            System.out.println("Digite a nota 1:");
            nota1 = sc.nextDouble();
            System.out.println("Digite a nota 2:");            
            nota2 = sc.nextDouble();
            sc.nextLine();

            soma = nota1 + nota2;
            media = soma/2;
            System.out.println("A media do ALuno(a)" + nomeAluno + " é: " + media);
             
        }
        
    }
}
