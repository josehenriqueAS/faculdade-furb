package A2;

public class Serie extends Midia implements Legendavel {
    private int temporadas;
    private double custoLegenda;

    public Serie(String descricao, double precoBase, int temporadas) {
        super(descricao, precoBase);
        this.temporadas = temporadas;

    }

    @Override
    public double calcularPreco() {
        return getPrecoBase() * temporadas;
    }

    @Override
    public double calcularCustoLegenda() {
        return calcularPreco() * 0.10;

    }

}
