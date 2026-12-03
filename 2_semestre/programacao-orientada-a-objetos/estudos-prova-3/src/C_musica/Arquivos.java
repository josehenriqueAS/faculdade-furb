package C_musica;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Arquivos {

    public static void salvarBinario(ArrayList<Musica> musicas, String arquivo) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(arquivo))) {
            for (Musica m : musicas) {
                dos.writeUTF(m.getTitulo());
                dos.writeDouble(m.getMinutos());
                dos.writeBoolean(m.isFavorita());
            }
        }
    }

    public static ArrayList<Musica> carregarBinario(String arquivo) throws IOException {
        ArrayList<Musica> lista = new ArrayList<>();
        try (DataInputStream dis = new DataInputStream(new FileInputStream(arquivo))) {
            while (true) {
                String titulo = dis.readUTF();
                double minutos = dis.readDouble();
                boolean favorita = dis.readBoolean();
                lista.add(new Musica(titulo, minutos, favorita));
            }
        } catch (EOFException e) {
            // fim do arquivo: encerra o laço
        }
        return lista;
    }

    public static void exportarTexto(ArrayList<Musica> musicas, String arquivo) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileOutputStream(arquivo))) {
            for (Musica m : musicas) {
                pw.println(m.getTitulo() + ";" + m.getMinutos() + ";" + m.isFavorita());
            }
        }
    }

    public static ArrayList<Musica> importarTexto(String arquivo) throws IOException {
        ArrayList<Musica> lista = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(arquivo))) {
            while (sc.hasNextLine()) {
                String[] partes = sc.nextLine().split(";");
                String titulo = partes[0];
                double minutos = Double.parseDouble(partes[1]);
                boolean favorita = Boolean.parseBoolean(partes[2]);
                lista.add(new Musica(titulo, minutos, favorita));
            }
        }
        return lista;
    }

    public static void registrarLog(String arquivo, String mensagem) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileOutputStream(arquivo, true))) {
            pw.println(mensagem);
        }
    }

    public static void salvar(ArrayList<Musica> musicas, String arquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            oos.writeObject(musicas);
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Musica> carregar(String arquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (ArrayList<Musica>) ois.readObject();
        }
    }
}
