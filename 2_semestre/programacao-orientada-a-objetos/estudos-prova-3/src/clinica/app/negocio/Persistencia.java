package clinica.app.negocio;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Persistencia {
    
public static void salvar(Clinica clinica, String arquivo) throws IOException{
    
    try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo))){

        oos.writeObject(clinica);

    }
}

public static  Clinica carregar(String arquivo) throws IOException, ClassNotFoundException{
    try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))){
       return (Clinica) ois.readObject();
    }
}
}