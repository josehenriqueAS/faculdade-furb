public class Playlist {

    private static final int CAPACIDADE = 100;

    private String nome;
    private Usuario dono;
    private Musica[] musicas;
    private int quantidade;

    public Playlist(String nome, Usuario dono) {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nome inválido: o nome da playlist não pode ser vazio."
            );
        }

        if (dono == null) {
            throw new IllegalArgumentException(
                    "Dono inválido: a playlist precisa ter um dono."
            );
        }

        this.nome = nome;
        this.dono = dono;
        this.musicas = new Musica[CAPACIDADE];
        this.quantidade = 0;
    }

    public String getNome() {
        return nome;
    }

    public Usuario getDono() {
        return dono;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public boolean adicionar(Musica musica) {

        if (musica == null) {
            throw new IllegalArgumentException(
                    "Não é possível adicionar uma música nula."
            );
        }

        if (quantidade >= CAPACIDADE) {
            return false;
        }

        musicas[quantidade] = musica;
        quantidade++;

        return true;
    }

    public Musica getNaPosicao(int indice) {

        if (indice < 0 || indice >= quantidade) {
            throw new IndexOutOfBoundsException(
                    "Posição inválida: " + indice
                    + ". A playlist possui " + quantidade + " músicas."
            );
        }

        return musicas[indice];
    }

    public boolean removerNaPosicao(int indice) {

        if (indice < 0 || indice >= quantidade) {
            throw new IndexOutOfBoundsException(
                    "Posição inválida: " + indice
                    + ". A playlist possui " + quantidade + " músicas."
            );
        }

        // Move as músicas seguintes uma posição para trás
        for (int i = indice; i < quantidade - 1; i++) {
            musicas[i] = musicas[i + 1];
        }

        // Limpa a última posição ocupada
        musicas[quantidade - 1] = null;

        quantidade--;

        return true;
    }

    public int getDuracaoTotalSegundos() {

        int total = 0;

        for (int i = 0; i < quantidade; i++) {
            total += musicas[i].getDuracaoSegundos();
        }

        return total;
    }

    public void reproduzirTudo() {

        for (int i = 0; i < quantidade; i++) {
            musicas[i].reproduzir();
        }
    }
}