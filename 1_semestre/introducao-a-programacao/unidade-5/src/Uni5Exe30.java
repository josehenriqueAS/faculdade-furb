import java.util.Scanner;

public class Uni5Exe30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, k, m;
       
        int somaDentro = 0;
        int somaFora = 0;

        System.out.println("Digite o valor de N");
        n = sc.nextInt();
        System.out.println("Digite o valor de K");
        k = sc.nextInt();
        System.out.println("Digite o valor de M");
        m = sc.nextInt();

        for (int atual = n; atual>0; atual-=k){
            System.out.println("Elemento analisado: " + atual);
            if (somaDentro + atual <=m){
                System.out.println(atual+ " Entrou");
                somaDentro+=atual;
            }
            else{
                System.out.println(atual+" Ficou fora da mochila");
                somaFora+=atual;
            }
        }
        System.out.println("Soma doas elementos que entraram: " + somaDentro);
        System.out.println("Soma dos elementos que ficaram fora: " + somaFora);

    }
}
