package biblioteca.negocio;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class PersistenciaBiblioteca extends Biblioteca {
    
    public static void  salvar(Biblioteca biblioteca, String arquivo) throws IOException{

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            oos.writeObject(biblioteca);
        } 

    }
    public static Biblioteca carregar(String arquivo) throws IOException, ClassNotFoundException {

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (Biblioteca) ois.readObject();
        } 

    }
}
