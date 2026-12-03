package D_produto;

import java.util.ArrayList;

public class TesteProduto {
    public static void main(String[] args) throws Exception {
        ArrayList<Produto> lista = new ArrayList<>();
        lista.add(new Produto("Caderno", 20, 3, false));
        lista.add(new Produto("Mochila", 100, 1, true));

        Arquivos.salvarBinario(lista, "produtos.bin");
        ArrayList<Produto> lidos = Arquivos.carregarBinario("produtos.bin");

        System.out.println("Produtos lidos: " + lidos.size());
        for (Produto p : lidos) {
            System.out.println(p);
        }
        Arquivos.registrarLog("produtos.log", "Teste concluído");
    }
}
