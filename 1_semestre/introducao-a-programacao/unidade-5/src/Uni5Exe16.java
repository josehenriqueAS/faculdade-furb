import java.util.Scanner;

public class Uni5Exe16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double somaGrupo=0;
        double mediaGrupo=0;
        double somamulheres=0;
        double mediaMulheres=0;
        char genero;
        double altura=Integer.MAX_VALUE;
        int qtdMulheres=1;
        int qtdGrupo=1;

        while (altura>0) {
            System.out.println("Digite a altura");
            altura= sc.nextDouble();
            if (altura==0) {
                break;
            }
            System.out.println("Digite o seu gênero, digite f, m ou o para outro");
            genero = Character.toLowerCase(sc.next().charAt(0));
            
            if (Character.toLowerCase(genero)=='f') {
                somamulheres +=altura;
                mediaMulheres= somamulheres/qtdMulheres;
                qtdMulheres++;
            }
            somaGrupo +=altura;
            mediaGrupo = somaGrupo/qtdGrupo;
            qtdGrupo++;
        }
        System.out.printf("Media de altura das mulheres: %.2f\n" , mediaMulheres);
        System.out.printf("Media do grupo: %.2f\n " , mediaGrupo);

    }
}
