import java.util.Scanner;

public class Uni6Exe10 {
    private Scanner sc = new Scanner(System.in);
    private int[] vetor= new int[50];
    private int posicaoFim=0;

    public Uni6Exe10(){
        int opcao;
        do{
            System.out.println("MENU");
            System.out.println("1 - Incluir valor");
            System.out.println("2- Pesquisar valor");
            System.out.println("3-Alterar valor");
            System.out.println("4- Excluir valor");
            System.out.println("5- Mostrar valores");
            System.out.println("6- Ordenar valores");
            System.out.println("7- Inverter valores");
            System.out.println("8- Sair do sistema");
            System.out.println("Digite a opção");
            opcao=sc.nextInt();
            switch (opcao) {
                case 1:
                    inserirValores();
                    
                    break;
                case 2:
                    pesquisarValores();
                    
                    break;
                case 3:
                   alterarValores();
                    
                    break;
                case 4:
                     excluirValores();
                    
                    break;
                case 5:
                    mostrarValores();
                    
                    break;
                case 6:
                    ordenarValores();
                    
                    break;
                case 7:
                    inverterValores();
                    
                    break;
                case 8:

                    System.out.println("Fim da execução do programa!");
                    break;
            
                default:
                    System.out.println("Opção inválida");
                    break;
            }
        } while(opcao!=8);
       
    }
    private void inverterValores() {
        int temp;
        for(int i=0; i<posicaoFim; i++){
            for(int j=0; j<i; j++){
                temp = vetor[i];
                vetor[i] = vetor[j];
                vetor[j]= temp;
            }
        }
        mostrarValores();
    }
    private void ordenarValores() {
      int temp;
      for(int i=0; i<posicaoFim-1; i++){
         if (vetor[i]> vetor[i+1]) {
            temp= vetor[i];
            vetor[i]= vetor[i+1];
            vetor[i+1]= temp;
            i= -1;
            
         }

      }
      mostrarValores();
    }
    private void excluirValores() {
        //faz a mesma coisa que o metodo faz(encontra um numero existente)
        //após encontrar o valor que o usuário informou, irá retornar a posição desse número
        int posicao= pesquisarValores();
        if (posicao!= -1) {
            for (int i=posicao; i<posicaoFim; i++){
                /*a posição escolhida será substituida pela próxima posição
            EX: vetor[posição 5] = vetor[posicao 5 +1 ] 
            nesse caso, a posição 5 receberá o valor que está na posição 6, que receberá
            o valor que está na posição 7, sucessivamente*/
            vetor[i]= vetor[i+1];
            }
            posicaoFim++;
            System.out.println("Valor excluído!");
            
        }
    }
    private void alterarValores() {
        //faz a mesma coisa que o metodo= encontrar um numero existente
        int posicaoAntiga=pesquisarValores();
        if (posicaoAntiga!= -1) {
            System.out.println("Digite um novo número");
            int numero = sc.nextInt();

            //pega o valor antigo na posição em que ele está e subsitui para a mesma posção
            vetor[posicaoAntiga]= numero;
            System.out.println("Número "+numero + " atualizado na posição " + posicaoAntiga);
            
        }
    }
    private int pesquisarValores() {
        System.out.println("Digite um numero para encontrar");
        int numero= sc.nextInt();
        for(int i=0; i<posicaoFim; i++){
            if (vetor[i]==numero) {
                System.out.println("Número "+numero+ " encontrado na posição "+ i);
                return i;    
            }
        }
        System.out.println("Númnero não encontrado");
        //esse -1 return significa que é um número que não existe
        return -1;
    
    }
    private void mostrarValores() {
       for(int i =0; i<posicaoFim;i++){
        System.out.print("| ");
        System.out.print(vetor[i]+ " ");
       }
       System.out.println("| ");
    }
    private void inserirValores(){
      //verificar se ainda há espaçõ no vetor
      if (posicaoFim<vetor.length) {
        System.out.println("Digite um número");
        int numero=sc.nextInt();
        //a ultima posicao recebendo o vetor inserido
        vetor[posicaoFim]=numero;
        //contador para a próxima posição
        posicaoFim++;
        System.out.println("Número: "+ numero+ " inserido na posição "+ posicaoFim);
      }else{
        System.out.println("Vetor cheio!");
      }

    }

    
    public static void main(String[] args) {
        Uni6Exe10 exe10 = new Uni6Exe10();
        exe10.inserirValores();
        exe10.pesquisarValores();
        exe10.alterarValores();
        exe10.excluirValores();
        exe10.mostrarValores();
        exe10.ordenarValores();
        exe10.inverterValores();
        


        
    }
}
