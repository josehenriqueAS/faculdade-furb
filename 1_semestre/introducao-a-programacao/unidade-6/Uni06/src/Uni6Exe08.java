import java.util.Scanner;

public class Uni6Exe08 {

    private Scanner sc = new Scanner(System.in);
    private int posicoes;
    private Double[] vetor;

    public Uni6Exe08() {
    }

    private void inserirValores() {

        System.out.print("Digite quantas posições terá o vetor: ");
        posicoes = sc.nextInt();
         // o tamanho que o usuario digitar vai pro vetor
        vetor = new Double[posicoes];

        for (int i = 0; i < posicoes; i++) {
            System.out.print("Digite um número: ");
            vetor[i] = sc.nextDouble();
        }
    }

    private void informarValores() {
               // o \t é tab pra dar espaço
        System.out.println("\nVALOR\tFREQUÊNCIA");

        for (int i = 0; i < vetor.length; i++) {

            int repetido = 0;
             //esse for verifica apenas as posições anteriores, se i=3 ele percorre 0,1,2, ele tem a finalidade de verificar numeros repetidos, por que no final não quero que imprima 2 coisas iguais, EX:1,2,3,4,1 sem essa parte vai imprimir valor 1 frequencia 1, e la no final de novo. E quero que imprima valor 1 - frequencia-2, o valor é imprimido so uma vez e a frequencia que muda. Antes de contar a frequência, você quer perguntar:"Existe outro 1 antes de mim?"É  isso que essa parte faz:

            for (int k = 0; k < i; k++) {
                //aqui verfica se em alguma posição anterior já foi repetido o numero e se sim guarda no contador, pra nao imprimir 2 vezes  o mesmo numero e a mesma frequencia
                if (vetor[i].equals(vetor[k])) {
                    repetido++;
                }
            }
                //aqui só entra valores do vetor que não são repetidos, para aumentar só a frequencia dele,
            if (repetido == 0) {
                    //quantas vezes o numero aparece
                int frequencia = 0;
                    //vai percorrer o vetor inteiro
                for (int j = 0; j < vetor.length; j++) {//aqui verifica a frequencia e coloca na variavel
                    if (vetor[i].equals(vetor[j])) {
                        frequencia++;
                    }
                }

                System.out.println(vetor[i] + "\t" + frequencia);
            }
        }
    }

    public static void main(String[] args) {

        Uni6Exe08 uni08 = new Uni6Exe08();

        uni08.inserirValores();
        uni08.informarValores();
    }
}