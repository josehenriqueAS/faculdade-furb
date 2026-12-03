package Udemy;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Program2 {
    public static void main(String[] args) {
        String path = "C:\\estudos\\names.txt.txt";
        FileReader fr = null;
        BufferedReader br = null;

        try {
            fr = new FileReader(path);
            br = new BufferedReader(fr);
            // bf = new BufferedReader(new FileReader(path)); pode ser assim tambem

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

                else if (fr != null) {
                    br.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
