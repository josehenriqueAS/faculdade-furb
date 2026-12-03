public class CorrecaoUni5Exe10 {
    public static void main(String[] args) {
        int registros=0;
        for (int i=0; i<=10000;i++){
            for(int j=0; j<=10000;j++){
                //System.out.println( i+ "-" + j);
                int soma = i+j;
                int total = (int)Math.pow(soma, 2);

                //transforma em string

                String termo1 = i+ "" +j;
                String termo2 = "" +total;

                if(termo1.equals(termo2)){
                    registros++;
                    System.out.println(i + " + " + j + " = " + soma + "->" + soma + "²" + " = " + total);
                    
                }
                if (registros==10) {
                    break;
                    
                }
            }
        }
    }
}
