import java.util.Scanner;

public class Uni5Exe27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int continuar = 1;
        int maiorDia = 0;
        int maiorProducao = -1;

        int maiorPeriodoProducao = -1;
        String maiorPeriodo = "";

        while (continuar == 1) {
            int dia;

            do {
                System.out.print("Dia: ");
                dia = sc.nextInt();

                if (dia < 1 || dia > 30) {
                    System.out.println("Dia inválido");
                }
            } while (dia < 1 || dia > 30);

            System.out.print("Produção da manhã: ");
            int manha = sc.nextInt();

            System.out.print("Produção da tarde: ");
            int tarde = sc.nextInt();

            double valor;

            if (dia <= 15) {
                int total = manha + tarde;

                if (manha > 100 && tarde > 100) {
                    valor = total * 0.80;
                } else {
                    valor = total * 0.50;
                }
            } else {
                valor = manha * 0.40 + tarde * 0.30;
            }

            System.out.printf("R$ %.2f (valor recebido)%n", valor);

            int producaoDia = manha + tarde;

            if (producaoDia > maiorProducao) {
                maiorProducao = producaoDia;
                maiorDia = dia;
            }

            if (manha > maiorPeriodoProducao) {
                maiorPeriodoProducao = manha;
                maiorPeriodo = "manhã";
            }

            if (tarde > maiorPeriodoProducao) {
                maiorPeriodoProducao = tarde;
                maiorPeriodo = "tarde";
            }

            System.out.print("Novo funcionário? (1.sim 2.não): ");
            continuar = sc.nextInt();
        }

        System.out.println("Dia de maior produção: " + maiorDia);
        System.out.println("Período em que mais produziu: " + maiorPeriodo +
                " com " + maiorPeriodoProducao + " peças");

        sc.close();
    }
}
    

