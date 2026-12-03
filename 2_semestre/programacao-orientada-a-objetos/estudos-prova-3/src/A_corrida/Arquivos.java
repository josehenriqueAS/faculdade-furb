package A_corrida;

import java.io.*;
import java.util.ArrayList;

public class Arquivos {

    public static void salvar(ArrayList<Corrida> corridas, String arquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            oos.writeObject(corridas);
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Corrida> carregar(String arquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (ArrayList<Corrida>) ois.readObject();
        }
    }

    public static void registrarLog(String arquivo, String mensagem) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileOutputStream(arquivo, true))) {
            pw.println(mensagem);
        }
    }
}
