package rangoja;

import java.util.Locale;

/**
 * Exceção verificável (checked): lançada quando o cliente tenta usar
 * mais cashback do que possui.
 */
public class SaldoInsuficienteException extends Exception {

    public SaldoInsuficienteException(double saldo, double valorSolicitado) {
        super(String.format(Locale.forLanguageTag("pt-BR"),
                "Saldo insuficiente: disponível R$ %.2f, solicitado R$ %.2f",
                saldo, valorSolicitado));
    }
}
