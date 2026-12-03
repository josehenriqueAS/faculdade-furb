public class Musica {

    private static int proximoId = 1;

    private final int id;
    private final String titulo;
    private final String artista;
    private final int duracaoSegundos;
    private int reproducoes;

    public Musica(String titulo, String artista, int duracaoSegundos) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser vazio.");
        }
        if (artista == null || artista.trim().isEmpty()) {
            throw new IllegalArgumentException("Artista não pode ser vazio.");
        }
        if (duracaoSegundos <= 0) {
            throw new IllegalArgumentException("Duração deve ser maior que zero.");
        }

        this.id = proximoId++;
        this.titulo = titulo;
        this.artista = artista;
        this.duracaoSegundos = duracaoSegundos;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }

    public int getDuracaoSegundos() {
        return duracaoSegundos;
    }

    public int getReproducoes() {
        return reproducoes;
    }

    public void reproduzir() {
        reproducoes++;
    }

    public String getDuracaoFormatada() {
        return String.format("%02d:%02d",
                duracaoSegundos / 60,
                duracaoSegundos % 60);
    }
}
