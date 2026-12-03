public class Uni5Exe03 {
    public static void main(String[] args) {
        double total = 0;
        for(int i=1; i<=100; i++){
           total = total + (1.0/i); // tem que colocar o ponto pra dar certo, ou trocar int pra double
    }
    //como sempre quem muda é o denominador 1/2, 1/3..., o i=denomidador
    System.out.printf("Valor da soma %.2f" , total);
 

    }
}
