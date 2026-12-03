import java.util.Scanner;

public class Uni5Exe13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a quantidade de paradas para abastecer");
        int paradas = sc.nextInt();
        double somaTotal = 0;
        double litrosTotal=0;

        for(int i= 1; i<=paradas; i++){
            System.out.println("Digite a quilometragem " +  i);
            double quilometragem = sc.nextDouble();
            System.out.println("Digite quantos Litros de combustivel é gasto no trajeto");
            double kmPorLitroNoTrajeto = sc.nextDouble();
            double kmPorLitro= quilometragem/kmPorLitroNoTrajeto;
            

            System.out.println("Parada " + i + ": " + kmPorLitro + "Km/L");
            
            somaTotal +=quilometragem;
            litrosTotal+= kmPorLitroNoTrajeto;
            
            

            if (i==paradas) {
             double mediaTotal = somaTotal/litrosTotal;
                
            System.out.printf("Quilometragem média obtida por litro: %.2f " , mediaTotal);
            break;

          }
            sc.close();
        }
    
    }
}
