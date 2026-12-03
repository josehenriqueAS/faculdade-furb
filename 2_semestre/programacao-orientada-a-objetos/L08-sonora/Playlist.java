import java.util.ArrayList;

public class Playlist {

    private final String nome;
    private final Usuario dono;
    private final ArrayList<Musica> musicas;

    public Playlist(String nome, Usuario dono) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da playlist não pode ser vazio.");
        }
        if (dono == null) {
            throw new IllegalArgumentException("Dono da playlist não pode ser nulo.");
        }

        this.nome = nome;
        this.dono = dono;
        this.musicas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public Usuario getDono() {
        return dono;
    }

    public int getQuantidade() {
        return musicas.size();
    }

    public boolean adicionar(Musica musica) {
        if (musica == null) {
            throw new IllegalArgumentException("A música não pode ser nula.");
        }
        return musicas.add(musica);
    }

    public Musica getNaPosicao(int indice) {
        return musicas.get(indice);
    }

    public boolean removerNaPosicao(int indice) {
        musicas.remove(indice);
        return true;
    }

    public int getDuracaoTotalSegundos() {
        int total = 0;

        for (Musica musica : musicas) {
            total += musica.getDuracaoSegundos();
        }

        return total;
    }

    public void reproduzirTudo() {
        for (Musica musica : musicas) {
            musica.reproduzir();
        }
    }
}
