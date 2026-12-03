package Questao2;

public class Produto {

    private String nome;
    private double preco;
    private int estoque;

    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public void vender(int quantidade) {

        if (quantidade > 0 && quantidade <= estoque) {

            estoque -= quantidade;

            System.out.println("Venda realizada!");

        } else {

            System.out.println(
                    "Venda não realizada. " +
                    "Quantidade inválida ou estoque insuficiente."
            );
        }
    }

    public void repor(int quantidade) {

        if (quantidade > 0) {

            estoque += quantidade;

            System.out.println("Estoque reposto!");

        } else {

            System.out.println(
                    "A quantidade deve ser positiva."
            );
        }
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {

        if (preco > 0) {

            this.preco = preco;

            System.out.println("Preço alterado!");

        } else {

            System.out.println(
                    "Preço inválido. " +
                    "O preço deve ser positivo."
            );
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getEstoque() {
        return estoque;
    }
}