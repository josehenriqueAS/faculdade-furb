import java.util.Scanner;

public class Uni4Exe06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o");
        char caractere = sc.next().charAt(0);
        caractere = Character.toUpperCase(caractere);
        if (caractere == 'M') {
            System.out.println("Masculino");     
        }else if (caractere == 'F') {
            System.out.println("Feminino");
            
        }else if (caractere == 'I') {
            System.err.println("Não Informado");
        }else {
            System.out.println("Entrada incorreta");
        }   
         
        sc.close();
        }

    }

