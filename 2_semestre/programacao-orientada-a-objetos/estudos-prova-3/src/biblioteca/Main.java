package biblioteca;

import java.util.ArrayList;

import siumladop3.Musica;

public class Main {
    public static void main(String[] args) throws Exception {

        ArrayList<Musica> lista = new ArrayList<>();

        lista.add(new Musica("Aurora", 4, true));
        lista.add(new Musica("Conversa fiada", 30, false));

        // 2. salvarBinario em "musicas.bin", carregarBinario, imprimir "Lidas do
        // binário: " + quantidade

        // 3. exportarTexto em "musicas.txt", importarTexto, imprimir cada música

        // 4. registrarLog em "musicas.log" com "Teste concluído"

        // 5. salvar em "musicas.dat", carregar, imprimir "Serializadas: " + quantidade

    }
}
