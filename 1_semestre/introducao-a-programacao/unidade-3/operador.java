public class operador {
    public static void main(String[] args) {
        int numero = 10;
        //numero = numero + 1;
        //numero++;
       // numero --;

       int x = 10;
       int y = 23;
       //x = x+y;
       x+=y;
       //x = x- y;
       x-=y;

       numero ++;
       ++numero;

       numero --;
       --numero;
      // x = x * y
       x*=y;
       //x = x/y;
       x/=y;
       //x = x% y;
       x%=y;

       String texto = "Amanhã é quinta-feira";
       System.out.println(texto.toUpperCase()); //toLowerCase()

       boolean ehPalavra = false;
       ehPalavra = (texto.equals("Amanhã é sexta-feira")) // equals só usa pra textos, ele compara, numeros ==
       System.out.println(ehPalavra);
    }

}
 