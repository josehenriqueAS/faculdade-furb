import java.util.Scanner;

public class Uni3Exe06 {
    private float pesoDoPrato;

    public Uni3Exe06 ( float pesoDoPrato){
        this.pesoDoPrato = pesoDoPrato;
    }
    public float calcularRefeicao(){

        return (((pesoDoPrato  * 1000) - 750) * 25) / 1000;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o peso do prato");
        float pesoDoPrato = sc.nextFloat();
        Uni3Exe06 uni = new Uni3Exe06(pesoDoPrato);
        System.out.printf("O valor total da refeição é R$%.2f" , uni.calcularRefeicao());
        sc.close();
    }

}

