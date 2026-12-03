package Udemy;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;


class Program {
  
    public static void main(String[] args) throws IOException {
        File f = new File("C:\\estudos\\names.txt.txt");
        Scanner sc =null;

        try {
            sc= new Scanner(f);
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
                
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally{
            if (sc != null) {
                sc.close();
                
            }
        }
    }
    
}