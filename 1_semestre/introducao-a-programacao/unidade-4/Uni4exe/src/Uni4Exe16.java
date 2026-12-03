import java.util.Scanner;

public class Uni4Exe16 {
    private int homemMaisVelho;
    private int mulherMaisVelha;
    private int homemMaisNovo;
    private int mulherMaisNova;
public Uni4Exe16(int homemMaisVelho, int mulherMaisVelha, int homemMaisNovo, int mulherMaisNova){
    this.homemMaisVelho = homemMaisVelho;
    this.mulherMaisVelha = mulherMaisVelha;
    this.homemMaisNovo = homemMaisNovo;
    this.mulherMaisNova = mulherMaisNova;

}public int CalcularSomaIdades (){
return homemMaisVelho + mulherMaisNova;

}public int CalcularProdutoIdades (){
    return homemMaisNovo * mulherMaisVelha;
}
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Digite a idade do homem mais velho:");
    int homemMaisVelho = scanner.nextInt();
    System.out.println("Digite a idade da mulher mais velha:");
    int mulherMaisVelha = scanner.nextInt();
    System.out.println("Digite a idade do homem mais novo:");
    int homemMaisNovo = scanner.nextInt();
    System.out.println("Digite a idade da mulher mais nova:");
    int mulherMaisNova = scanner.nextInt();

    Uni4Exe16 uni4Exe16 = new Uni4Exe16(homemMaisVelho, mulherMaisVelha, homemMaisNovo, mulherMaisNova);
    System.out.printf("Soma das idades do homem mais velho e da mulher mais nova: %d\n", uni4Exe16.CalcularSomaIdades());
    System.out.printf("Produto das idades do homem mais novo e da mulher mais velha: %d\n", uni4Exe16.CalcularProdutoIdades());
    scanner.close();
}
}
