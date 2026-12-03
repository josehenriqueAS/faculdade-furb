import java.util.Scanner;

public class exercicio27refeito {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
         System.out.println("Digite a hora de chegada");
         int horaChegada = sc.nextInt();
         System.out.println("Digite o minuto de chegada");
         int minutoChegada = sc.nextInt();
         System.out.println("Digite a hora de saída");
         int horaSaida = sc.nextInt();
         System.out.println("Digite o minuto de saida");
         int minutoSaida = sc.nextInt();

         if (horaChegada < 0 || horaSaida <0 ||
            minutoChegada >59 || minutoSaida > 59
         ) {
            System.out.println("Dados invalidos");
         }else{
            

         }



    }
}
