package A2;

public abstract class Midia {
    private String descricao;
    private double precoBase;

    public Midia(String descricao, double precoBase) {
        this.descricao = descricao;
        this.precoBase = precoBase;
    }

    public abstract double calcularPreco();

    public double getPrecoBase() {
        return precoBase;
    }

    public String getDescricao() {
        return descricao;
    }

}
