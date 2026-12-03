package Questao2;

public class App {

    public static void main(String[] args) {

        Produto produto =
                new Produto("Notebook", 3500.00, 10);

        System.out.println("Produto: " + produto.getNome());
        System.out.printf(
                "Preço: R$ %.2f%n",
                produto.getPreco()
        );
        System.out.println(
                "Estoque: " + produto.getEstoque()
        );

        System.out.println("\n--- Venda ---");

        produto.vender(3);

        System.out.println(
                "Estoque: " + produto.getEstoque()
        );

        System.out.println("\n--- Reposição ---");

        produto.repor(5);

        System.out.println(
                "Estoque: " + produto.getEstoque()
        );

        System.out.println(
                "\n--- Tentando colocar preço negativo ---"
        );

        produto.setPreco(-100);

        System.out.printf(
                "Preço atual: R$ %.2f%n",
                produto.getPreco()
        );

        System.out.println(
                "\n--- Alterando para um preço válido ---"
        );

        produto.setPreco(4000);

        System.out.printf(
                "Preço atual: R$ %.2f%n",
                produto.getPreco()
        );

        System.out.println(
                "\n--- Tentando vender mais que o estoque ---"
        );

        produto.vender(100);

        System.out.println(
                "Estoque final: " + produto.getEstoque()
        );
    }
}