
import java.util.Scanner;

public class Uni6Exe05 {
    private Scanner sc = new Scanner(System.in);
    private String[] perguntas = new String[] {
            "Gosta de música sertaneja?",
            "Gosta de futebol?",
            "Gosta de seriados?",
            "Gosta de redes sociais?",
            "Gosta da Oktoberfest?"
    };

    private Uni6Exe05() {

    }

    private String[] rapaz = new String[perguntas.length];
    private String[] moca = new String[perguntas.length];
    private int afinidade = 0;

    private void lerRespostasrapaz() {
        for (int i = 0; i < perguntas.length; i++) {
            System.out.println(perguntas[i]);
            System.out.println("Digite SIM, NÃO ou IND");
            rapaz[i] = sc.next();
        }
    }

    private void lerRespostasmoca() {
        for (int i = 0; i < perguntas.length; i++) {
            System.out.println(perguntas[i]);
            System.out.println("Digite SIM, NÃO ou IND");
            moca[i] = sc.next();
        }
    }

    private void calcularAfinidade() {
        for (int i = 0; i < perguntas.length; i++) {
            // calcular mesmas respostas
            // se um respondeu IND e o outro s ou n
            //se um respondeu sim e o outro nao

            if (rapaz[i].equalsIgnoreCase("SIM")&&
                moca[i].equalsIgnoreCase("SIM")) {
                    afinidade += 3;
            }
            else if (moca[i].equalsIgnoreCase("IND")&&
                    rapaz[i].equalsIgnoreCase("IND")) {
                        afinidade+=3;
            }
            else if (rapaz[i].equalsIgnoreCase("NÃO")&&
                     moca[i].equalsIgnoreCase("NÃO")) {
                        afinidade+=3;
            }
            else if (rapaz[i].equalsIgnoreCase("IND")&&
                    (moca[i].equalsIgnoreCase("SIM") ||
                     moca[i].equalsIgnoreCase("NÃO"))) {
                        afinidade+=1;  
            }
                       
            else if (moca[i].equalsIgnoreCase("IND")&&
                    (rapaz[i].equalsIgnoreCase("SIM") || 
                    rapaz[i].equalsIgnoreCase("NÃO"))) {
                        afinidade+=1;  
            }
            
            else if (moca[i].equalsIgnoreCase("SIM")&&
                     rapaz[i].equalsIgnoreCase("NÃO")) {
                        afinidade-=2;
            }

        }
    }
    private void escreverAfinidade(){
            if (afinidade==15) {
                System.out.println("Casem");
            }
           else if (afinidade>=10 && afinidade<=14) {
                System.out.println("Vocês tem muita coisa em comum");
            }
            else if (afinidade>=5 && afinidade<=9) {
                System.out.println("Talvez não dê certo :(");
            }
            else if (afinidade>=0 && afinidade<=4) {
                System.out.println("Vale um encontro");
            }
            else if (afinidade<=-1 && afinidade>=-9) {
                System.out.println("Melhor não perder tempo");
            }
            else if (afinidade==-10) {
                System.out.println("Vocês se provocam");
            }
        

    }
    public static void main(String[] args) {
        Uni6Exe05 uni05 = new Uni6Exe05();
        uni05.lerRespostasrapaz();
        uni05.lerRespostasmoca();
        uni05.calcularAfinidade();
        uni05.escreverAfinidade();
    }

}
