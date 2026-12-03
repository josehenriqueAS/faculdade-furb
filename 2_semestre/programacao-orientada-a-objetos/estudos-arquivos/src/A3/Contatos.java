package A3;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Contatos {
    

    public static void main(String[] args) throws IOException {

        File f = new File("contatos.csv");
        

        try (PrintWriter pw = new PrintWriter(f)) {
            pw.println("Ana;ana@furb.br;20");
            
        } 
        exibir(f);
        System.out.println("-------------------------");

        try(PrintWriter pw = new PrintWriter(new FileOutputStream(f, true))){
            pw.println("Beto;beto@furb.br;17");
            
        }
        exibir(f);
         System.out.println("-------------------------");

         try(PrintWriter pw = new PrintWriter(new FileOutputStream(f, true))){
            pw.println("Carla;carla@furb.br;19");

         }
         exibir(f);
         
        


        
    }
    public static void exibir(File f) throws IOException{

        try (Scanner sc = new Scanner(f)) {

            while (sc.hasNext()) {
               String linha = sc.nextLine();
               String[] partes = linha.split(";");

               String nome= partes[0];
               String email = partes[1];
               int idade = Integer.parseInt(partes[2]);

               System.out.println(nome + " (" + idade + " anos) - " + email);

            }
            
        } 
        
    }
}
