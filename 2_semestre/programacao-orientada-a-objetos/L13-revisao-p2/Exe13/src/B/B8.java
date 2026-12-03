package B;

public class B8 {
/*
 * B8
 * Problema 1: a variável é do tipo Peca. O enunciado pede o tipo da
 *     abstração: ItemSetup placa = new Peca(...).
 * Problema 2: getSolicitante() devolve o objeto Cliente, e Cliente não tem
 *     toString(). Sai algo como "Solicitante: setup.Cliente@4e25154f".
 *     Correção: orcamento.getSolicitante().getNome().
 * Problema 3: println(orcamento.getItens()) imprime a lista inteira numa
 *     linha só, entre colchetes e separada por vírgulas. O pedido é exibir
 *     um item por linha com for-each:
 *     for (ItemSetup i : orcamento.getItens()) { System.out.println(i); }
 * Problema 4: a última linha adiciona a mesma placa de novo. Isso lança
 *     IllegalStateException sem try/catch, e o programa termina com erro.
 *     Correção:
 *     try {
 *         orcamento.adicionarItem(placa);
 *     } catch (IllegalStateException e) {
 *         System.out.println("Erro: " + e.getMessage());
 *     }
 */
}
