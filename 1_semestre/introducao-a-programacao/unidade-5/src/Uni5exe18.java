import java.util.Scanner;

public class Uni5exe18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n=1, canal,pessoas, qtdTotal=0, assistindo4=0, assistindo5=0, assistindo9=0,assistindo12=0;
       double percentual4=0,percentual5=0,percentual9=0,percentual12=0, pessoasAssistindo=0;


      

        while (n>0) {
            System.out.println("Digite o canal");
            canal=sc.nextInt();
             if (canal==0) {
                break;
            }
            

            System.out.println("Numero de pessoas assistindo?");
            pessoas = sc.nextInt();


            pessoasAssistindo +=pessoas;

            if (canal==4) {
                 assistindo4 += pessoas;
                
            }
            if (canal==5) {
                 assistindo5+= pessoas;
                 
            }
            if (canal==9) {
                assistindo9+= pessoas;
                
            }
            if (canal==12) {
                assistindo12 += pessoas;
                
            }
        
           

        }
        //percentual fora pois no while ainda esta mudando 
        percentual4 = (assistindo4 / pessoasAssistindo) *100;
        percentual5 = (assistindo5 / pessoasAssistindo) *100;
        percentual9 = (assistindo9 / pessoasAssistindo)*100;
        percentual12 = (assistindo12 / pessoasAssistindo) *100;
        
        System.out.println("Percentual de audiência do canal 4: %"+ percentual4);  
        System.out.println("Percentual de audiência do canal 5: %" + percentual5);
        System.out.println("Percentual de audiência do canal 9: %" + percentual9);
        System.out.println("Percentual de audiência do canal 12: %" + percentual12);
        
    }
}
