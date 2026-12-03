import java.util.Scanner;

public class Uni3Exe01 {
    private int largura;
    private int comprimento;

    public Uni3Exe01 (int largura, int comprimento){
        this.largura = largura;
        this.comprimento = comprimento;

    }   
    public int areaTotal(){
        return this.comprimento * this.largura;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o comprimento do retângulo");
        int comprimento = sc.nextInt();
        System.out.println("Digite a largura do retângulo");
        int largura = sc.nextInt();
        Uni3Exe01 retangulo = new Uni3Exe01 (largura, comprimento);
        System.out.println("A área total do retângulo é: " + retangulo.areaTotal());
         sc.close();



    }
    
}
