public class Uni5Exe04 {
    public static void main(String[] args) {
       double numerador = 3;
       double denomidador= 2;
       double multiplicador =2;
       double resultado = 0;

       for(int i =1; i<=20; i++){
        resultado += (numerador / denomidador);//resultado = resultado +numerador....
        numerador+=2;
        denomidador += numerador -1;
       }
    }
}
