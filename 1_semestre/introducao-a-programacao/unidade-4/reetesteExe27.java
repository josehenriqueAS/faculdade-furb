import java.util.Scanner;

public class reetesteExe27 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         

         System.out.println("Digite a hora de chegada");
         int horaChegada = sc.nextInt();
         System.out.println("Digite o minuto de chegada");
         int minutoChegada = sc.nextInt();
         System.out.println("Digite a hora de saída");
         int horaSaida = sc.nextInt();
         System.out.println("Digite o minuto de saida");
         int minutoSaida = sc.nextInt();

        boolean chegadaHoraValida = horaChegada >= 0 && horaChegada <= 23;
        boolean saidaHoraValida = horaSaida >= 0 && horaSaida <= 23;
        boolean chegadaMinutoValido = minutoChegada >= 0 && minutoChegada <= 59;
        boolean saidaMinutoValido = minutoSaida >= 0 && minutoSaida <= 59;

        if (!chegadaHoraValida || !saidaHoraValida || !chegadaMinutoValido || !saidaMinutoValido) {
            System.out.println("Dados inválidos, por favor insira horas entre 0 e 23 e minutos entre 0 e 59.");
        } else {
            int chegadaMinutos = horaChegada * 60 + minutoChegada;
            int saidaMinutos = horaSaida * 60 + minutoSaida;
            int duracaoTotalEstacionado = saidaMinutos - chegadaMinutos;

            if (duracaoTotalEstacionado < 0 || duracaoTotalEstacionado > 1440) {
                System.out.println("Dados inválidos");
            } else {
                int horas = duracaoTotalEstacionado / 60;
                int minutos = duracaoTotalEstacionado % 60;
                int horasCobradas;

                if (duracaoTotalEstacionado < 30) {
                    horasCobradas = 1;
                } else {
                    horasCobradas = (duracaoTotalEstacionado + 59) / 60;
                }

                double precoTotal;
                if (horasCobradas == 1) {
                    precoTotal = 5.00;
                } else if (horasCobradas == 2) {
                    precoTotal = 10.00;
                } else if (horasCobradas == 3) {
                    precoTotal = 17.50;
                } else if (horasCobradas == 4) {
                    precoTotal = 25.00;
                } else {
                    precoTotal = 25.00 + 10.00 * (horasCobradas - 4);
                }

                System.out.println("Tempo estacionado = " + horas + " horas " + minutos + " minutos");
                System.out.println("Horas cobradas = " + horasCobradas);
                System.out.printf("Preço a pagar = R$%.2f\n", precoTotal);
            }
        }

        sc.close();



         

    

         
    }
}
