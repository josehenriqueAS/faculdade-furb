package rangoja;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CentralCobranca {

    // atributo de associação (papel "cobrancas", 0..*)
    private final List<Cobravel> cobrancas = new ArrayList<>();

    public void registrar(Cobravel cobranca) {
        if (cobranca == null) {
            throw new IllegalArgumentException("A cobrança não pode ser nula.");
        }
        cobrancas.add(cobranca);
    }

    public double calcularTotalAReceber() {
        double total = 0.0;
        for (Cobravel cobranca : cobrancas) {
            total += cobranca.calcularValorCobrar();
        }
        return total;
    }

    public int getQuantidadeCobrancas() {
        return cobrancas.size();
    }

    public String gerarRelatorio() {
        StringBuilder sb = new StringBuilder();
        for (Cobravel cobranca : cobrancas) {
            sb.append(cobranca.gerarComprovante()).append("\n");
        }
        sb.append(String.format(Locale.forLanguageTag("pt-BR"),
                "Total a receber: R$ %.2f", calcularTotalAReceber()));
        return sb.toString();
    }
}
