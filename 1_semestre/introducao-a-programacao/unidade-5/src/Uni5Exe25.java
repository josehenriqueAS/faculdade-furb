import java.util.Scanner;

public class Uni5Exe25 {

    public static void main(String[] args) {
        int d=0;
        int e=0;
        Scanner sc = new Scanner(System.in);
        char jogada;

        while (true) {
            System.out.println("Digite D para jogador da direita marcar o ponto ou E para o da esquerda");
            jogada = sc.next().charAt(0);
            if (jogada=='d'|| jogada=='D') {
                d++;
            }else if (jogada=='e'|| jogada=='E') {
                e++;
            }
            System.out.println("Direita: "+ d);
            System.out.println("Esquerda: "+ e);
                                //math abs ignora a ordem
            if ((d>=21 || e>=21) && Math.abs(d-e)>=2) {
                break;
            }
        } 
        if (d>e) {
            System.out.println("Jogador da direita venceu");
        }
        else{
            System.out.println("Jogador da esquerda venceu");
        }
        
    }
}