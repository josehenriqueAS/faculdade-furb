import java.util.ArrayList;
import java.util.List;
public class CentralCobranca {
    private final List<Cobravel> cobrancas = new ArrayList<>();

    public void registrar(Cobravel cobranca) { 
        if (cobranca == null) throw new IllegalArgumentException("Cobrança não pode ser nula."); cobrancas.add(cobranca); 
    }

    public double calcularTotalAReceber() { 
        double total = 0; for (Cobravel c : cobrancas) total += c.calcularValorCobrar(); return total; 
    }

    public int getQuantidadeCobrancas() { 
        return cobrancas.size(); 
    }

    public String gerarRelatorio() {
        StringBuilder sb = new StringBuilder();
        for (Cobravel c : cobrancas) sb.append(c.gerarComprovante()).append(System.lineSeparator());
        sb.append(String.format(java.util.Locale.forLanguageTag("pt-BR"), "Total a receber: R$ %.2f", calcularTotalAReceber()));
        return sb.toString();
    }
}
