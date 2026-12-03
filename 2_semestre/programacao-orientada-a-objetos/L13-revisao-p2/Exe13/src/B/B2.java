package B;

public class B2 {

   /*
 * B2
 * (a) Um item repetido é um argumento válido (o item existe e está certo);
 *     o que impede a operação é o ESTADO do orçamento, que já o contém.
 *     Então a exceção correta é IllegalStateException. IllegalArgumentException
 *     fica só para o item null, que é um argumento inválido por si só.
 * (b) Adicionar a placa de vídeo e depois adicioná-la de novo.
 *     Obtido: IllegalArgumentException.
 *     Esperado: IllegalStateException "Item já incluído no orçamento".
 * (c) if (itens.contains(item)) {
 *         throw new IllegalStateException("Item já incluído no orçamento");
 *     }
 */
}
