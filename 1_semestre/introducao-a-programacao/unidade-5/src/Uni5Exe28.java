import java.util.Scanner;

public class Uni5Exe28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double percentual1 = 0, percentual2 = 0, percentual3 = 0, percentual4 = 0, total = 0;
        int nenhumDeNos = 0, cpm22 = 0, skank = 0, jota = 0, voto = 0;
        String resposta = " ";

        do {
            System.out.println("Digite o seu voto\n 1- Nenhum de nós\n 2-CPM22 \n 3- Skank \n 4-Jota Quest");
            voto = sc.nextInt();

            if (voto < 0 || voto > 4) {
                System.out.println("Voto inválido");

            } else if (voto == 1) {
                nenhumDeNos++;
                total++;

            } else if (voto == 2) {
                cpm22++;
                total++;
            } else if (voto == 3) {
                skank++;
                total++;
            } else if (voto == 4) {
                jota++;
                total++;
            }

            System.out.println("Mais um voto: s (SIM) / n (NÃO)?");
            resposta = sc.next();

        }

        while (resposta.equalsIgnoreCase("s"));

        percentual1 = (nenhumDeNos * 100) / total;
        percentual2 = (cpm22 * 100) / total;
        percentual3 = (skank * 100) / total;
        percentual4 = (jota * 100) / total;

        System.out.println("Total nenhum de nós: " + nenhumDeNos + " votos");
        System.out.println("Total Cpm 22: " + cpm22 + " votos");
        System.out.println("Total Skank: " + skank + " votos");
        System.out.println("Total Jota Quest: " + jota + " votos");



        // vencedor
       if (nenhumDeNos > cpm22 &&
                nenhumDeNos > skank &&
                nenhumDeNos > jota) {
            System.out.println("O vencedor: nenhum de nós: " + percentual1 + " %");
        } else if (cpm22 > nenhumDeNos &&
                cpm22 > skank &&
                cpm22 > jota) {
            System.out.println("Vencedor: Cpm22 " + percentual2 + " %");
        } else if (skank > nenhumDeNos &&
                skank > cpm22 &&
                skank > jota

        ) {
            System.out.println("Vencedor: Skank " + percentual3 + " %");
        } else {
            System.out.println("Vencedor: Jota " + percentual4 + " %");
        }

    }
}
