import java.util.Scanner;

public class Uni2Exe03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double raio = 0;
        double pi = 3.14159;

        System.out.println("Digite o raio");
        raio = sc.nextDouble();

        double area = ( Math.pow(raio, 2)) * pi;

        System.out.println("A area da faixa é :" + area);
        sc.close();

        
    }
}
