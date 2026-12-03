import java.util.Scanner;

public class Uni6Exe09 {
    public Scanner sc = new Scanner(System.in);
    // 30 clientes(posições) e 3 dados= sexo=0; nota=1, idade=2 (3 posições)
    private int[][]dados = new int[30][3];

    private Uni6Exe09(){

    }
    private void inserirDados(){
        //percorre o vetor
        for(int i =0; i<30; i++){
            //i+1 por que nao existe cliente 0
            System.out.println("Cliente " + (i+1));
            //na posição i guarda a o sexo do cliente na posição 0
            System.out.println("Sexo do cliente(1-F, 2-M)");
            dados[i][0] = sc.nextInt();
            //na posição i guarda a nota que o cliente deu na posição 1 do outro
            System.out.println("Digite a nota do cliente");
            dados[i][1] = sc.nextInt();
            System.out.println("");
            System.out.println("Digite a idade do cliente");
            dados[i][2]= sc.nextInt();

            /*exemplo:Usuário digita:
            usuario digita :
            Sexo: 1
            Nota: 8
            Idade: 25

            A matriz fica:
            dados[0][0] = 1
            dados[0][1] = 8
            dados[0][2] = 25 
            
            Segundo cliente:

            Sexo: 2
            Nota: 10
            Idade: 40

            Fica:
            dados[1][0] = 2
            dados[1][1] = 10
            dados[1][2] = 40
            */
        }

    }
    private double mediaCinema(){
        int soma=0;
        for(int i=0; i<30; i++){
            soma += dados[i][1];
           
        }
        //media total, sempre fora do for
        return (double) soma/30;
    }
    private double mediaHomens(){
        int somaHomens=0;
        int contadorHomens=0;
        for(int i =0; i<30; i++){
            if (dados[i][0] == 2 ) {
                somaHomens +=dados[i][1];
                contadorHomens++;
            }
        }
        return (double)somaHomens/contadorHomens;

    }
    private int notaMulherMaisJovem(){
        //ponho esse integer porque quando ler a primeira idade vai ser menor que esse numero e automaticamente entrar no loop, sendo assim iniciando a comparação real. 
        int mulherMaisJovem= Integer.MAX_VALUE;
        int notaMulherMaisJovem =0;
        for(int i=0; i<30; i++){
            if (dados[i][0]==1 && dados[i][2]<mulherMaisJovem) {
                //aqui atualiza toda vez que entrar uma mais nova
                mulherMaisJovem= dados[i][2];
                //aqui a atualiza a nota
                notaMulherMaisJovem = dados[i][1];
            }

        }
        return notaMulherMaisJovem;

    }
    private int mulheresAcima50(){
        int contadorAcima50=0;
        double media = mediaCinema();
        for(int i=0; i<30; i++){
           if (dados[i][0]==1 && dados[i][2]>50 && dados[i][1]>media) {
            contadorAcima50++;
           }
        }
        return contadorAcima50;
        

    }
    private void informarValores(){
        System.out.println("Nota media recebida pelo cinema: " + mediaCinema());
        System.out.println("Nota média dos homens: "+ mediaHomens());
        System.out.println("Nota da mulher mais jovem: " + notaMulherMaisJovem());
        System.out.println("Quantidade de mulheres com mais de 50 anos que deram nota acima da média do cinema: " + mulheresAcima50());

    }
public static void main(String[] args) {
    Uni6Exe09 uni09 = new Uni6Exe09();
    uni09.inserirDados();
    uni09.informarValores();
   }

    
}
