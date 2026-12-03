package rangoja;

public class AssinaturaClube implements Cobravel {

    private double valorMensal;
    private int meses;

    // atributo de associação
    private Cliente cliente;

    public AssinaturaClube(Cliente cliente, double valorMensal, int meses) {
        if (cliente == null) {
            throw new IllegalArgumentException("A assinatura precisa de um cliente.");
        }
        if (valorMensal <= 0) {
            throw new IllegalArgumentException("O valor mensal deve ser positivo: " + valorMensal);
        }
        if (meses < 1) {
            throw new IllegalArgumentException("A assinatura deve ter pelo menos 1 mês: " + meses);
        }
        this.cliente = cliente;
        this.valorMensal = valorMensal;
        this.meses = meses;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getValorMensal() {
        return valorMensal;
    }

    public int getMeses() {
        return meses;
    }

    @Override
    public double calcularValorCobrar() {
        double total = valorMensal * meses;
        if (meses >= 12) {
            total *= 0.85; // 15% de desconto
        }
        return total;
    }
}
