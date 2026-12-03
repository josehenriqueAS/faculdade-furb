public class Uni5Exe21 {
    public static void main(String[] args) {
        double alturaChico=150f, alturaZe=110f;
        int anos=0;


        while(alturaZe<=alturaChico){
           
                alturaZe+=3;
                alturaChico +=2;
                anos++;

        }
        System.out.println("A quantidade de anos necessarios para que Zé seja maior que Chico é: "+ anos);

        

    }
    
}

