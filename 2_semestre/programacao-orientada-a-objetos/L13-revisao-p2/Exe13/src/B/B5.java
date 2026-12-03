package B;

public class B5 {
    // obviamente o contador tem que ir depois da verficiação, se não ele conta um
    // preço invalido

    /*
 * B5
 * (a) O contador é incrementado ANTES da validação. Um item inválido lança
 *     a exceção, mas o número já foi consumido.
 * (b) Criar um item válido, tentar um com precoBase 0, criar outro válido.
 *     Obtido: códigos 1 e 3.
 *     Esperado: códigos 1 e 2.
 * (c) public ItemSetup(String descricao, double precoBase) {
 *         if (precoBase <= 0) {
 *             throw new IllegalArgumentException("Preço base inválido");
 *         }
 *         totalItens++;
 *         codigo = totalItens;
 *         this.descricao = descricao;
 *         this.precoBase = precoBase;
 *     }
 */
}
