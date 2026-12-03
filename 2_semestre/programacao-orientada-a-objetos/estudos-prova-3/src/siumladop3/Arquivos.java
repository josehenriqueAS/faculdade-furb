package siumladop3;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Arquivos {

    public static void salvarBinario(ArrayList<Musica> musica, String arquivo) throws IOException {

        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(arquivo))) {
            for (Musica m : musica) {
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

        }
        return lista;
    }

    public static void exportarTexto(ArrayList<Musica> musica, String arquivo) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileOutputStream(arquivo))) {
            for (Musica m : musica) {
                pw.println(m.getTitulo() + ";" + m.getMinutos() + ";" + m.isFavorita());

            }
            pw.close();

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

// aqui no main testa se a serialização binaria ta funcionando mesmo

/*
 * public static void main(String[] args) throws Exception {
 * ArrayList<Musica>lista = new ArrayList<>();
 * lista.add(new Musica("Aurora", 4, true));
 * lista.add(new Musica("Conversa Fiada", 30, false));
 * 
 * Arquivos.salvarBinario(lista, "musicas.bin");
 * ArrayList<Musica> lidas = Arquivos.carregarBinario("musicas.bin");
 * 
 * System.out.println("Lidas do binario: " + lidas.size());
 * 
 * for(Musica m: lidas){
 * System.out.println(m);
 * }
 * 
 * }
 */
