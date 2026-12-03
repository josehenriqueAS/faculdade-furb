package B;

public class B7 {
/*
 * B7
 * (a) O método se chama "tostring" (s minúsculo), então ele não sobrescreve
 *     o toString() de Object: é um método novo que ninguém chama.
 * (b) System.out.println(item);
 *     Obtido: algo como "setup.Peca@1b6d3586" (nome da classe + hash).
 *     Esperado: "1 - Placa de vídeo - R$ 2500.0".
 *     Com @Override em cima, o compilador dá erro: "method does not override
 *     or implement a method from a supertype".
 *     O @Override vale para métodos de Object porque toda classe em Java
 *     estende Object implicitamente e herda o toString() dele. Sobrescrever
 *     um método herdado é sobrescrita igual, seja ele abstrato, de interface
 *     ou concreto, e a anotação faz o compilador conferir isso.
 * (c) @Override
 *     public String toString() {
 *         return getCodigo() + " - " + getDescricao() + " - R$ " + calcularPreco();
 *     }
 */
}
