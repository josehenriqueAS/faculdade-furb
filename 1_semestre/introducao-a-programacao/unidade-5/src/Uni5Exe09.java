import java.util.Scanner;

public class Uni5Exe09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" numero de alunos");
        int alunos = Integer.parseInt(sc.nextLine());
        String  nomes18anos= "";
        int qtdAcimade20 = 0;


        for(int i=0; i<alunos; i++){
            System.out.println("Digite o nome do aluno");
           String nome = sc.nextLine();
            System.out.println("Digite a idade so aluno");
            //resolve o bug do nextline
            int idade = Integer.parseInt(sc.nextLine());

            if (idade==18) {
                nomes18anos +=nome + " ";
              }
             
            else if (idade>20) {
                qtdAcimade20++;
    }

    System.out.println("alunos com 18: "+ nomes18anos);
    System.out.println("Alunos acima de 20: " + qtdAcimade20);
}
}
}
