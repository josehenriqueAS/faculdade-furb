
import java.util.Scanner;

public class ProvaExeMochila {

    static final int tamanho = 5;
    static final int capacidade = 15;

    String[] valores = new String[tamanho];
    int[] pesos = new int[tamanho];

    // Construtor
    public ProvaExeMochila() {
        Scanner sc = new Scanner(System.in);
        int opcao;
        do {

            System.out.println("MENU");
            System.out.println("1 - Inserir item");
            System.out.println("2 - Imprimir mochila");
            System.out.println("3 - Mostrar item mais pesado");
            System.out.println("4 - Ordenar mochila");
            System.out.println("5 - Excluir item");
            System.out.println("0- Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Digite o nome do item: ");
                    String valor = sc.nextLine();

                    System.out.print("Digite o peso: ");
                    int peso = sc.nextInt();
                    sc.nextLine();

                    inserir(valor, peso);

                    break;

                case 2:

                    imprimirMochila();

                    break;

                case 3:

                    System.out.println("Item mais pesado: "
                            + valorItemMaisPesado());

                    break;

                case 4:

                    ordenarMochila();

                    break;

                case 5:

                    System.out.print("Digite o item para excluir: ");
                    String item = sc.nextLine(); 

                    excluirItemMochila(item);

                    break;

                case 0:

                    System.out.println("Programa encerrado");

                    break;

                default:

                    System.out.println("Opção inválida");

            }

        } while (opcao != 0);

        sc.close();

    }

    // a) Inserir
    public void inserir(String valor, int peso) {

        int pesoAtual = 0;
        int posicaoLivre = -1;

        for (int i = 0; i < tamanho; i++) {

            pesoAtual += pesos[i];

            if (valores[i] == null && posicaoLivre == -1) {
                posicaoLivre = i;
         }

        }

        if (posicaoLivre == -1) {
            System.out.println("Não tenm espaço disponível na mochila");
            return;
        }

        if (pesoAtual + peso > capacidade) {
            System.out.println("Não foi possível inserir, peso máximo excedido");
            return;
         }

        valores[posicaoLivre] = valor;
        pesos[posicaoLivre] = peso;

        System.out.println("Item inserido com sucesso");

}

    // b- imprimir na ordem inversa
    public void imprimirMochila() {

        System.out.println("\n Itens da mochila:");

        for (int i = tamanho - 1; i >= 0; i--) {

            if (valores[i] != null) {

                System.out.println("Valor: " + valores[i]
                        + " | Peso: " + pesos[i]);

         }
        }
    }

    // c) item mais pesado
    public String valorItemMaisPesado() {

        int maisPesado = -1;
        String item = " ";

        for (int i = 0; i < tamanho; i++) {

            if (valores[i] != null && pesos[i] > maisPesado) {

                maisPesado = pesos[i];
                item = valores[i];

            }

        }

        return item;

    }

    // d) Ordenar
    public void ordenarMochila() {
        for (int i = 0; i < tamanho - 1; i++) {

            for (int j = 0; j < tamanho - 1 - i; j++) {

                if (pesos[j] > pesos[j + 1]) {

                    int auxPeso = pesos[j];
                    pesos[j] = pesos[j + 1];
                    pesos[j + 1] = auxPeso;

                    String auxValor = valores[j];
                    valores[j] = valores[j + 1];

                }
            }
        }

        System.out.println("Mochila ordenada com sucesso");

    }

    // e) Excluir 
    public void excluirItemMochila(String item) {

        int posicao = -1;

        for (int i = 0; i < tamanho; i++) {

            if (valores[i] != null && valores[i].equals(item)) {

                posicao = i;
                break;

            }

        }
        if (posicao == -1) {

            System.out.println("O item não existe");
            return;
        }
        for (int i = posicao; i < tamanho - 1; i++) {

            valores[i] = valores[i + 1];
            pesos[i] = pesos[i + 1];
        }
        valores[tamanho - 1] = null;
        pesos[tamanho - 1] = 0;

        System.out.println("Item removido com sucesso");

    }

    public static void main(String[] args) {

    new ProvaExeMochila();

    }

}

