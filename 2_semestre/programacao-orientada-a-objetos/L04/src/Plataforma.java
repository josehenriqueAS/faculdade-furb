public class Plataforma {

    private static final int CAPACIDADE = 500;

    private Musica[] musicas;
    private Usuario[] usuarios;

    private int totalMusicas;
    private int totalUsuarios;

    public Plataforma() {
        musicas = new Musica[CAPACIDADE];
        usuarios = new Usuario[CAPACIDADE];

        totalMusicas = 0;
        totalUsuarios = 0;
    }

    public boolean cadastrarMusica(Musica musica) {

        if (musica == null) {
            return false;
        }

        if (totalMusicas >= CAPACIDADE) {
            return false;
        }

        musicas[totalMusicas] = musica;
        totalMusicas++;

        return true;
    }

    public boolean cadastrarUsuario(Usuario usuario) {

        if (usuario == null) {
            return false;
        }

        if (totalUsuarios >= CAPACIDADE) {
            return false;
        }

        usuarios[totalUsuarios] = usuario;
        totalUsuarios++;

        return true;
    }

    // Busca por ID
    public Musica buscarMusicaPorId(int id) {

        for (int i = 0; i < totalMusicas; i++) {

            if (musicas[i].getId() == id) {
                return musicas[i];
            }
        }

        return null;
    }

    // Sobrecarga: busca por título
    public Musica buscarMusica(String titulo) {

        if (titulo == null) {
            return null;
        }

        for (int i = 0; i < totalMusicas; i++) {

            if (musicas[i].getTitulo().equalsIgnoreCase(titulo)) {
                return musicas[i];
            }
        }

        return null;
    }

    // Busca usuário por ID
    public Usuario buscarUsuarioPorId(int id) {

        for (int i = 0; i < totalUsuarios; i++) {

            if (usuarios[i].getId() == id) {
                return usuarios[i];
            }
        }

        return null;
    }

    public int getTotalMusicas() {
        return totalMusicas;
    }

    public int getTotalUsuarios() {
        return totalUsuarios;
    }
}