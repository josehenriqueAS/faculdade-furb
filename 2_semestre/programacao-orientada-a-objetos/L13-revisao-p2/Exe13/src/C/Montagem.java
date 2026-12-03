package C;

public class Montagem extends ItemSetUp {

    private int horas;

    public Montagem(String descricao, double precoBase, int horas) {
        super(descricao, precoBase);
        if (horas <= 0) {
            throw new IllegalArgumentException("Quantidade de horas inválida");
        }
        this.horas = horas;
    }

    public int getHoras() {
        return horas;
    }

    @Override
    public double calcularPreco() {
        return getPrecoBase() * horas;
    }
}