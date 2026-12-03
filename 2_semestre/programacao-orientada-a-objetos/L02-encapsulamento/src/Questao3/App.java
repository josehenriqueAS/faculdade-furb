package Questao3;

import java.util.Locale;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        System.out.print(
                "Digite o número da primeira conta: ");
        int numero1 = sc.nextInt();
        sc.nextLine();

        System.out.print(
                "Digite o titular da primeira conta: ");
        String titular1 = sc.nextLine();

        System.out.print(
                "Digite o número da segunda conta: ");
        int numero2 = sc.nextInt();
        sc.nextLine();

        System.out.print(
                "Digite o titular da segunda conta: ");
        String titular2 = sc.nextLine();

        Conta conta1 = new Conta(numero1, titular1);

        Conta conta2 = new Conta(numero2, titular2);

        // Depósitos na primeira conta
        conta1.depositar(1000);
        conta1.depositar(700);

        // Depósito na segunda conta
        conta2.depositar(5000);

        // Saque na segunda conta
        conta2.sacar(3000);

        // Transferência da segunda para a primeira
        conta2.transferir(conta1, 1800);

        // Exibição dos dados
        System.out.println();

        System.out.println(
                "Titular: " + conta1.getTitular());

        System.out.printf(
                "Saldo: R$ %.2f%n",
                conta1.getSaldo());

        System.out.println();

        System.out.println(
                "Titular: " + conta2.getTitular());

        System.out.printf(
                "Saldo: R$ %.2f%n",
                conta2.getSaldo());

        sc.close();
    }
}