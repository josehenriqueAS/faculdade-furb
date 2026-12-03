import java.util.Scanner;

public class Uni4Exe04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número maior que 0");
        float valor = sc.nextFloat();
        if (valor % 1 != 0) {
            System.out.println("Casas decimais foram digitadas");
        }else{
            System.out.println("Casas decimais não foram digitadas");
        } sc.close();
    } 
}
