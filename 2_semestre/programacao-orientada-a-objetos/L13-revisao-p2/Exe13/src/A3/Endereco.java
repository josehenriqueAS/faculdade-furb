package A3;

public class Endereco {
    private String rua;
    private int numero;

    public Endereco(String rua, int numero) {
        this.rua = rua;
        this.numero = numero;
    }

    public String getRua() {
        return rua;
    }

    public int getNumero() {
        return numero;
    }

    /*
 * Por que a Versão 1 é um erro de modelagem, mesmo compilando:
 *
 * A Versão 1 usa "Pedido extends Endereco", ou seja, herança. Herança
 * representa a relação "é um", e um Pedido NÃO é um Endereço: o pedido
 * apenas TEM um endereço de entrega. O compilador aceita porque a sintaxe
 * está correta, mas o significado está errado.
 *
 * Isso traz problemas práticos: o Pedido herda tudo o que é público em
 * Endereco, expondo dados que deveriam*/

}

