import java.util.Scanner;

public class Uni5Exe05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a quantidade");
        int n = sc.nextInt();
        int numero = 8;
        String resultado ="";

        for (int i =1; i<=n; i++){

            if(i == 1){
                resultado= numero + ",";

            }else{

                if ( i%2 ==0){

                    //par
                    resultado += (numero +2) + ",";
                } else {

                    //impar
                    numero = numero *2;
                    resultado += numero + ",";
                }
            }
        }
        System.out.println(resultado);
    }
}
