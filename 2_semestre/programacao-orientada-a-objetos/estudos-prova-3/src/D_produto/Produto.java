package D_produto;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;
    private boolean promocao;

    public Produto(String nome, double preco, int quantidade, boolean promocao) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.promocao = promocao;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getQuantidade() { return quantidade; }
    public boolean isPromocao() { return promocao; }

    // total = preço x quantidade; em promoção tem 10% de desconto
    public double getTotal() {
        double total = preco * quantidade;
        if (promocao) {
            total = total * 0.9;
        }
        return total;
    }

    public String toString() {
        String s = nome + " - " + quantidade + " x R$ " + String.format("%.2f", preco)
                   + " = R$ " + String.format("%.2f", getTotal());
        if (promocao) {
            s += " (promoção)";
        }
        return s;
    }
}
