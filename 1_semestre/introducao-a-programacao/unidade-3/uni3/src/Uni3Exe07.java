import java.util.Scanner;

public class Uni3Exe07 {
    private float qtDeLatas, qtGarrafasPequenas, qtGarrafasGrandes;

    public Uni3Exe07 (float qtDeLatas, float qtGarrafasPequenas, float qtGarrafasGrandes){
        this.qtDeLatas = qtDeLatas;
        this.qtGarrafasPequenas = qtGarrafasPequenas;
        this.qtGarrafasGrandes = qtGarrafasGrandes;

        
    }
    public float calcularLitros(){
        return (qtDeLatas * 350f) + (qtGarrafasPequenas * 600f) + (qtGarrafasGrandes * 2000f);
    }
    public float calcularGastos(){
        return (qtDeLatas + qtGarrafasPequenas + qtGarrafasGrandes) / 1000f;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a quantidade de latas de 350ml: ");
        float qtDeLatas = sc.nextFloat();
        System.out.println("Digite a quantiodade de garrafas 600ml: ");
        float qtGarrafasPequenas = sc.nextFloat();
        System.out.println("Digite a quantidade de garrafas grandes de 2L: ");
        float qtGarrafasGrandes = sc.nextFloat();
        Uni3Exe07 uni = new Uni3Exe07(qtDeLatas, qtGarrafasGrandes, qtGarrafasPequenas);
        System.out.printf("O total de litros de refrigerante: %d  ",uni.calcularLitros()); 

        sc.close();
        

       
        
    }
}
