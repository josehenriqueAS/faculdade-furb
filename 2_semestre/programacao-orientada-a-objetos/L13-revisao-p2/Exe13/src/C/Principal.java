package C;

public class Principal {
    public static void main(String[] args) {
        System.out.println("Itens criados: " + ItemSetUp.getTotalItens());

        Cliente marina = new Cliente("Marina Souza", "123.456.789-00");
        Orcamento orcamento = new Orcamento(marina, "Blumenau", 7);

        ItemSetUp placa = new Peca("Placa de vídeo", 2500.0, 1);
        ItemSetUp monitor = new Peca("Monitor 27 polegadas", 1200.0, 3);
        ItemSetUp montagem = new Montagem("Montagem e cabeamento", 80.0, 2);

        orcamento.adicionarItem(placa);
        orcamento.adicionarItem(monitor);
        orcamento.adicionarItem(montagem);

        System.out.println("Solicitante: " + orcamento.getSolicitante().getNome());
        System.out.println("Entrega: " + orcamento.getCidadeEntrega()
                + ", em " + orcamento.getPrazoEntrega() + " dias");

        for (ItemSetUp item : orcamento.getItens()) {
            System.out.println(item);
        }

        System.out.println("Valor total: R$ " + orcamento.calcularValorTotal());
        System.out.println("Garantia estendida: R$ " + orcamento.calcularTotalGarantia());

        try {
            orcamento.adicionarItem(placa);
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            ItemSetUp montagemInvalida = new Montagem("Montagem extra", 80.0, 0);
            orcamento.adicionarItem(montagemInvalida);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        /*
         * Por que a montagem inválida consumiu um código (a última linha mostra 4)?
         * R= Em Java, o super(...) tem que ser a primeira instrução do construtor
         * da subclasse. No new Montagem(..., 80.0, 0), o construtor de ItemSetUp
         * roda primeiro: o preço base 80.0 é válido, o contador vai de 3 para 4 e
         * o código 4 é atribuído. Só depois, de volta no construtor de Montagem,
         * as horas são validadas e a exceção é lançada, com o código já consumido.
         * Diferença para o item c) da A1: na Senha, a validação e o incremento
         * estão no MESMO construtor, e a validação vem antes do ++. Aqui, a
         * validação das horas é da subclasse e só acontece depois do super, ou
         * seja, depois do incremento.
         */
        System.out.println("Itens criados: " + ItemSetUp.getTotalItens());
    }
}