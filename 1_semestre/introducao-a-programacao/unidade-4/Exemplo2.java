import java.util.Scanner;

public class Exemplo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println( "Informe sua idade");
        int idade = sc.nextInt();
        System.out.println("Você é doador de sangue?");
        String respostaDoador = sc.next(); // pra ver se usuario esta escrevendo texto
        boolean doador = false;
        if (respostaDoador.equalsIgnoreCase("sim") 
           || respostaDoador.equalsIgnoreCase("S")){
        doador = true;
        }
        System.out.println("Você é estudante?");
        boolean estudante = sc.nextBoolean();
        if (idade < 18 || idade >= 60 || doador || estudante) {
            System.out.println("Meia entrada");
            
        }else{
            System.out.println("Entrada cheia");
        }


        sc.close();
    }

}
