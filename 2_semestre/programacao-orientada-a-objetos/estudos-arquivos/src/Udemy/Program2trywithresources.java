package Udemy;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Program2trywithresources {

   public static void main(String[] args) {
        String path = "C:\\estudos\\names.txt.txt";
        

        try(BufferedReader br = new BufferedReader(new FileReader(path))) {
           

            String line = br.readLine();

            while (line != null) { // enquanto line nao for nulo, ta lendo o arquivo com sucesso
                System.out.println(line);
                line = br.readLine();

            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        finally {
            try {
                if (br != null) {
                    br.close();
                }

                else if (br != null) {
                    br.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}


