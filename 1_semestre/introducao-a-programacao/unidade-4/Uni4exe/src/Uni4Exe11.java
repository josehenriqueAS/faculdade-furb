import java.util.Scanner;

public class Uni4Exe11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Idade do primeiro irmão");
        int idadePrimeiroIrmão = sc.nextInt();
         System.out.println("Idade do segundo irmão");
        int idadeSegundoIrmão = sc.nextInt();
         System.out.println("Idade do terceiro irmão");
        int idadeTerceiroIrmão = sc.nextInt();
        if (idadePrimeiroIrmão == idadeSegundoIrmão && idadeSegundoIrmão == idadeTerceiroIrmão) {
            System.out.println("TRIGEMEOS");
            
        }else if (idadePrimeiroIrmão == idadeSegundoIrmão ||
            idadePrimeiroIrmão == idadeTerceiroIrmão ||
            idadeSegundoIrmão == idadeTerceiroIrmão
        ) {
            System.out.println("GEMEOS");
        }else {
            System.out.println("APENAS IRMÃOS");
        } sc.close();
        
        
        

        

    }
}
