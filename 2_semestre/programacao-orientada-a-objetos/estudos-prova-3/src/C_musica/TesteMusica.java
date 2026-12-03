package C_musica;

import java.util.ArrayList;

public class TesteMusica {
    public static void main(String[] args) throws Exception {
        ArrayList<Musica> lista = new ArrayList<>();
        lista.add(new Musica("Aurora", 4, true));
        lista.add(new Musica("Conversa Fiada", 30, false));

        Arquivos.salvarBinario(lista, "musicas.bin");
        ArrayList<Musica> lidas = Arquivos.carregarBinario("musicas.bin");
        System.out.println("Lidas do binário: " + lidas.size());

        Arquivos.exportarTexto(lista, "musicas.txt");
        ArrayList<Musica> importadas = Arquivos.importarTexto("musicas.txt");
        for (Musica m : importadas) {
            System.out.println(m);
        }

        Arquivos.registrarLog("musicas.log", "Teste concluído");

        Arquivos.salvar(lista, "musicas.dat");
        ArrayList<Musica> serializadas = Arquivos.carregar("musicas.dat");
        System.out.println("Serializadas: " + serializadas.size());
    }
}
