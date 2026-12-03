import java.util.Scanner;

public class Uni4exe27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Hora de chegada: ");
        int horaChegada = sc.nextInt();
        System.out.print("Minuto de chegada: ");
        int minutoChegada = sc.nextInt();
        System.out.print("Hora de saída: ");
        int horaSaida = sc.nextInt();
        System.out.print("Minuto de saída: ");
        int minutoSaida = sc.nextInt();

        int chegadaTotal = horaChegada * 60 + minutoChegada;
        int saidaTotal = horaSaida * 60 + minutoSaida;
        int duracaoMinutos = saidaTotal - chegadaTotal;

        if (duracaoMinutos < 0) {
            System.out.println("Dados inválidos: saída anterior à chegada.");
        } else {
            int horas = duracaoMinutos / 60;
            int minutosRestantes = duracaoMinutos % 60;

            int horasAPagar;
            if (duracaoMinutos == 0) {
                horasAPagar = 1;
            } else if (minutosRestantes >= 30) {
                horasAPagar = horas + 1;
            } else {
                horasAPagar = horas;
            }

            if (horasAPagar == 0) {
                horasAPagar = 1;
            }

            double preco;
            if (horasAPagar <= 2) {
                preco = horasAPagar * 5.0;
            } else if (horasAPagar <= 4) {
                preco = 2 * 5.0 + (horasAPagar - 2) * 7.5;
            } else {
                preco = 2 * 5.0 + 2 * 7.5 + (horasAPagar - 4) * 10.0;
            }

            String saida = String.format("Preço cobrado = R$%.2f", preco).replace('.', ',');
            System.out.println(saida);
        }

        sc.close();
    }
}
