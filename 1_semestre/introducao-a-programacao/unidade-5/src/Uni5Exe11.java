public class Uni5Exe11 {
    public static void main(String[] args) {
        
     int total=1, quebradosNaHora=1;

     for(int i=1; i<16; i++){
      quebradosNaHora*=3;
      total +=quebradosNaHora;
     }
     System.out.println(" total quebrado no dia: " + total);

    }
}
