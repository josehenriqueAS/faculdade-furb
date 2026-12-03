package C;

public class Peca extends ItemSetUp implements ComGarantia {

    private int quantidade;

    public Peca(String descricao, double precoBase, int quantidade) {
        super(descricao, precoBase);
        this.quantidade = quantidade;

    }

    public int getQuantidade() {
        return quantidade;
    }

    @Override
    public double calcularPreco() {
        double preco = getPrecoBase() * quantidade;
        if (quantidade >= 3) {
            preco = preco * 0.9;
        }
        return preco;
    }

    @Override
    public double calcularGarantiaEstendida() {
        return calcularPreco() * 0.15;
    }

}
