package cacaaoserros;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class B1 {
    public static void salvar(ArrayList<String> nomes) throws IOException{
    File f = new File("nomes.txt");
        try(PrintWriter pw = new PrintWriter(new FileOutputStream(f))){
           for (String n : nomes) {
            pw.println(n);
           }
        }
        
    }
    public static void main(String[] args) throws IOException {
        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Ana");
        nomes.add("Beto");
        nomes.add("Caio");
        salvar(nomes);
        
    }
}
