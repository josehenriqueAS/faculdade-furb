package B;

public class B4 {
   /*
 * B4
 * (a) O laço lança a exceção no primeiro item que for diferente do
 *     procurado, sem olhar o resto da lista. E com a lista vazia o laço
 *     nem roda, então nenhuma exceção é lançada.
 * (b) Teste 1: lista com 3 itens, remover o 2º.
 *     Obtido: exceção "Item não encontrado", porque o 1º item já é diferente.
 *     Esperado: o 2º item é removido.
 *     Teste 2: lista vazia, remover qualquer item.
 *     Obtido: nada acontece, sem exceção.
 *     Esperado: IllegalStateException "Item não encontrado no orçamento".
 * (c) public void removerItem(ItemSetup item) {
 *         if (!itens.remove(item)) {
 *             throw new IllegalStateException("Item não encontrado no orçamento");
 *         }
 *     }
 *     O remove devolve false quando o item não está na lista, o que cobre
 *     também a lista vazia.
 */
}
