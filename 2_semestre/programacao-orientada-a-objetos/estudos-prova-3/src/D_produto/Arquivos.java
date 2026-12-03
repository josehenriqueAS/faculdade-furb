package D_produto;

import java.io.*;
import java.util.ArrayList;

public class Arquivos {

    public static void salvarBinario(ArrayList<Produto> produtos, String arquivo) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(arquivo))) {
            for (Produto p : produtos) {
                dos.writeUTF(p.getNome());
                dos.writeDouble(p.getPreco());
                dos.writeInt(p.getQuantidade());
                dos.writeBoolean(p.isPromocao());
            }
        }
    }

    public static ArrayList<Produto> carregarBinario(String arquivo) throws IOException {
        ArrayList<Produto> lista = new ArrayList<>();
        try (DataInputStream dis = new DataInputStream(new FileInputStream(arquivo))) {
            while (true) {
                String nome = dis.readUTF();
                double preco = dis.readDouble();
                int quantidade = dis.readInt();
                boolean promocao = dis.readBoolean();
                lista.add(new Produto(nome, preco, quantidade, promocao));
            }
        } catch (EOFException e) {
            // fim do arquivo
        }
        return lista;
    }

    public static void registrarLog(String arquivo, String mensagem) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileOutputStream(arquivo, true))) {
            pw.println(mensagem);
        }
    }
}
