package Questao3;

public class Conta {

    private int numero;
    private String titular;
    private double saldo;

    public Conta(int numero, String titular) {

        this.numero = numero;
        this.titular = titular;
        this.saldo = 0;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {

        if (valor >= 0) {

            saldo += valor;

        } else {

            System.out.println(
                    "Não é possível depositar " +
                            "um valor negativo.");
        }
    }

    public void sacar(double valor) {

        if (valor < 0) {

            System.out.println(
                    "Não é possível sacar " +
                            "um valor negativo.");

        } else if (valor > saldo) {

            System.out.println(
                    "Saldo insuficiente.");

        } else {

            saldo -= valor;
        }
    }

    public void transferir(Conta destino, double valor) {

        if (valor < 0) {

            System.out.println(
                    "Não é possível transferir " +
                            "um valor negativo.");

        } else if (valor > saldo) {

            System.out.println(
                    "Saldo insuficiente para " +
                            "realizar a transferência.");

        } else {

            saldo -= valor;
            destino.depositar(valor);
        }
    }
}