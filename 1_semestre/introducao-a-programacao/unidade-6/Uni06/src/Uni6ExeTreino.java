import java.util.Scanner;

public class Uni6ExeTreino {
    private Scanner sc = new Scanner(System.in);
    private int[]vetor = new int[10];
    int posicaoFim=0;

    private Uni6ExeTreino(){
        int opcao = 0;
        do{
            System.out.println("MENU");
            System.out.println("1 - Inserir valor");
            System.out.println("2 - Mostrar valores");
            System.out.println("3 - Pesquisar valor");
            System.out.println("4 - Alterar valor");
            System.out.println("5 - Excluir valor");
            System.out.println("6 - Ordenar valores");
            System.out.println("7 - Inverter valores");
            System.out.println("8 - Sair");
            opcao =sc.nextInt();
            switch (opcao) {
                case 1:
                    inserirValores();
                    
                    break;
                case 2:
                    mostrarValores();
                    
                    break;
                case 3:
                    pesquisarValores();
                    
                    break;
                case 4:
                    alterarValor();
                    
                    break;
                case 5:
                    excluirValor();
                    break;
                case 6:
                    ordenarValores();
                    break;
                case 7:
                    inverterValores();
                    
                    break;
                case 8:
                    System.out.println("Fim da execução do programa");
                    break;
            
                default:
                    System.out.println("Numero digitado é invalido, insira de acordo com o menu");
                    break;
            } 

        }while(opcao!=8);

    }

    private void inverterValores() {
        int temp;
        for(int i=0; i<posicaoFim; i++){
            for(int j=0; j<posicaoFim; i++){
                temp = vetor[i];
                vetor[i] = vetor[j];
                vetor[j]= temp;

            }
        }
        mostrarValores();
    }

    private void ordenarValores() {
        //variavel que todos os numeros do vetor vão passar pra comparar
        int temp; 
       for(int i =0; i<posicaoFim; i ++){
        //compara se na próxima posição o valor é maior
        if (vetor[i]> vetor[i+1]) {
            //ordena em ordem crescente
            vetor[i] = vetor[i+1];
        }
       }
    }

    private void excluirValor() {
        int posicao = pesquisarValores();
        if (posicao!= -1) {
        for(int i=0; i<posicaoFim; i++){
           //pra excluir só é somar a posição +1 na posiçao i
           vetor[i]=  vetor[i+1];
         }
         //tem que atualizar essa tambem pra sempre marcar a ultima posição
         posicaoFim++;
         System.out.println("Valor excluído");
       } 
    }

    private void alterarValor() {
        int posicaoAntiga = pesquisarValores();
        if (posicaoAntiga != -1) {
            System.out.println("Digite um novo número inteiro");
            int numero = sc.nextInt();
                vetor[posicaoAntiga] = numero;
                System.out.println(" novo numero " + numero+ " substituiu o antigo na posição "+ posicaoAntiga);
        }
    }

    private int pesquisarValores() {
        System.out.println("Digite um numero ");
        int pesquisado=0;
        for(int i=0; i<posicaoFim; i++){
            if (pesquisado==vetor[i]) {
                System.out.println("Numero" + pesquisado+"encontrado na posição " + i);
                return i;
            }
        }
        System.out.println("Numero não encontrado");
        return -1;
    }

    private void mostrarValores() {
        for(int i=0; i<posicaoFim;i++){
            System.out.print("| ");
            System.out.println(vetor[i]+ " ");

        }
        System.out.print("|");
    }

    private void inserirValores() {
        if (posicaoFim<vetor.length) {
            System.out.println("Digite um numero");
            vetor[posicaoFim]=sc.nextInt();
            posicaoFim++;
        }
        
    }
    public static void main(String[] args) {
        Uni6ExeTreino unitreino= new Uni6ExeTreino();
        unitreino.inserirValores();
        unitreino.mostrarValores();
        unitreino.pesquisarValores();
        unitreino.alterarValor();
        unitreino.excluirValor();
        unitreino.ordenarValores();
        unitreino.inverterValores();
    }
}
