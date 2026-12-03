package B;

public class B3 {
    // a ordem nesse caso importa

    /*
 * B3
 * (a) O teste de lotado vem antes do teste de repetido, mas o enunciado
 *     pede null, depois repetido, depois lotado.
 * (b) Lista com 5 itens, tentar adicionar um item que já está nela.
 *     Obtido: "Orçamento lotado".
 *     Esperado: "Item já incluído no orçamento".
 * (c) if (item == null) throw new IllegalArgumentException("Item inválido");
 *     if (itens.contains(item)) throw new IllegalStateException("Item já incluído no orçamento");
 *     if (itens.size() >= 5) throw new IllegalStateException("Orçamento lotado");
 */
}
