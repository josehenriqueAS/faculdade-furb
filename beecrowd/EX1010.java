import java.util.Locale;
import java.util.Scanner;

public class EX1010 {
public static void main(String[] args) {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);
    int codigo1 = sc.nextInt();
    int numeroPecas1 = sc.nextInt();
    double valor1= sc.nextDouble();

    
    int codigo2 = sc.nextInt();
    int numeroPecas2 = sc.nextInt();
    double valor2= sc.nextDouble();


    double valorAPagar = (valor1 *numeroPecas1) + (valor2 *numeroPecas2);

    System.out.printf("VALOR A PAGAR: R$ %.2f%n", valorAPagar);
  sc.close();
}
    
}