import java.util.Scanner;

public class Uni5Exe17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numeroInscricao=1;
        double altura;
        double atletaMaisBaixo =Integer.MAX_VALUE;
        int inscricaoMaisbaixo=0;
        double atletaMaisAlto = 0;
        int inscricaoMaisalto=1;
        double somaGrupo = 0;
        double mediaGrupo = 0;
        int qtdGrupo = 0;

        while (numeroInscricao > 0) {
            System.out.println("Digite o numero de Inscrição do atleta:");
            numeroInscricao = sc.nextInt();
            if (numeroInscricao == 0) {
                break;
            }
            System.out.println("Digite a altura");
            altura = sc.nextDouble();
            somaGrupo += altura;
            qtdGrupo++;
            mediaGrupo = somaGrupo / qtdGrupo;
            


            if (altura < atletaMaisBaixo) {
                atletaMaisBaixo = altura;
                inscricaoMaisbaixo = numeroInscricao;
            }
            if (altura > atletaMaisAlto) {
                atletaMaisAlto = altura;
                inscricaoMaisalto = numeroInscricao;
            }

            
        }
          

        System.out.println("O atleta mais baixo tem: " + atletaMaisBaixo + " numero de inscrição é: "+ inscricaoMaisbaixo );
        System.out.println("O atleta mais alto tem: " + atletaMaisAlto+ " seu numero de inscrição é: "+ inscricaoMaisalto);
        System.out.println("A altura média do grupo é: "+ mediaGrupo);

    }
}
