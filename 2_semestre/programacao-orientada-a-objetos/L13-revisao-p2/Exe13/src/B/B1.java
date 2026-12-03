package B;

public class B1 {
   /*
 * B1
 * (a) O "> 5" só bloqueia quando a lista já tem 6 itens. Com exatamente
 *     5 itens, 5 > 5 é falso e o 6º item é adicionado.
 * (b) Lista com 5 itens, adicionar mais um.
 *     Obtido: item adicionado, lista com 6 itens.
 *     Esperado: IllegalStateException "Orçamento lotado".
 * (c) if (itens.size() >= 5) {
 *         throw new IllegalStateException("Orçamento lotado");
 *     }
 *     itens.add(item);
 */

}
