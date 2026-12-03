package B_trem;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Arquivos {

    // linha;capacidade;passageiros
    public static void exportarTexto(ArrayList<Trem> trens, String arquivo) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileOutputStream(arquivo))) {
            for (Trem t : trens) {
                pw.println(t.getLinha() + ";" + t.getCapacidade() + ";" + t.getPassageiros());
            }
        }
    }

    public static ArrayList<Trem> importarTexto(String arquivo) throws IOException {
        ArrayList<Trem> lista = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(arquivo))) {
            while (sc.hasNextLine()) {
                String[] partes = sc.nextLine().split(";");
                String linha = partes[0];
                int capacidade = Integer.parseInt(partes[1]);
                int passageiros = Integer.parseInt(partes[2]);
                lista.add(new Trem(linha, capacidade, passageiros));
            }
        }
        return lista;
    }

    public static void registrarLog(String arquivo, String mensagem) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileOutputStream(arquivo, true))) {
            pw.println(mensagem);
        }
    }
}
