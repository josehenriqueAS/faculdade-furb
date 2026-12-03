package A2;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

        /*
         * Item a)
         * Ao declarar as variáveis com o tipo Midia, uso o polimorfismo: consigo
         * tratar todas as mídias da mesma forma e chamar o mesmo método para todas,
         * e cada objeto executa a sua própria versão (Filme e Serie calculam o preço
         * de jeitos diferentes). Além disso, se novas classes de mídia forem criadas,
         * o código do main continua funcionando sem precisar ser alterado.
         */

        Midia filme = new Filme("Interstellar", 20);
        Midia serie = new Serie("Dark", 15.0, 3);
        Midia documentario = new Documentario("history", 11.5);

        ArrayList<Midia> catalogo = new ArrayList<>();
        catalogo.add(filme);
        catalogo.add(serie);
        catalogo.add(documentario);

        /*
         * Item b)
         * Com o laço original do colega, o custo de legenda do documentário NÃO
         * entrou no total. O laço só verificava "m instanceof Serie", e o
         * Documentario não é uma Serie: ele estende Midia e implementa Legendavel.
         * Por isso o if era falso para ele e o custo era ignorado, mesmo o
         * documentário sendo legendável.
         */

        double totalLegenda = 0;
        for (Midia m : catalogo) { /*
                                    * Item c)
                                    * No instanceof vai a interface Legendavel. Assim, qualquer classe que
                                    * implemente essa interface entra no total, inclusive classes que ainda
                                    * nem foram criadas, sem precisar alterar o laço.
                                    *
                                    * O cast (Legendavel) serve para liberar o acesso ao método
                                    * calcularCustoLegenda(). A variável m é do tipo Midia, e a classe Midia
                                    * não tem esse método, então o Java só permite chamá-lo depois de tratar
                                    * o objeto como Legendavel.
                                    */
            if (m instanceof Legendavel) {
                totalLegenda += ((Legendavel) m).calcularCustoLegenda();

            }
        }
        System.out.println("=== Catálogo ===");
        for (Midia m : catalogo) {
            System.out.println(m.getDescricao() + ": R$ " + m.calcularPreco());
        }
        System.out.println("Total de legenda: R$ " + totalLegenda);
    }
}
