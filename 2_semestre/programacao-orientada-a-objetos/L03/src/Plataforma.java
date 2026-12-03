
public class Plataforma {

    private static final int CAPACIDADE_MAXIMA = 500;

    private Musica[] musicas;
    private Usuario[] usuarios;

    private int totalMusicas;
    private int totalUsuarios;

    public Plataforma() {
        musicas = new Musica[CAPACIDADE_MAXIMA];
        usuarios = new Usuario[CAPACIDADE_MAXIMA];

        totalMusicas = 0;
        totalUsuarios = 0;
    }

    public boolean cadastrarMusica(Musica musica) {

        if (musica == null) {
            return false;
        }

        if (totalMusicas >= CAPACIDADE_MAXIMA) {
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

        if (totalUsuarios >= CAPACIDADE_MAXIMA) {
            return false;
        }

        usuarios[totalUsuarios] = usuario;
        totalUsuarios++;

        return true;
    }

    public Musica buscarMusicaPorId(int id) {

        for (int i = 0; i < totalMusicas; i++) {
            if (musicas[i].getId() == id) {
                return musicas[i];
            }
        }

        return null;
    }

    public Musica buscarMusica(String titulo) {

        if (titulo == null) {
            return null;
        }

        for (int i = 0; i < totalMusicas; i++) {
            if (musicas[i].getTitulo().equals(titulo)) {
                return musicas[i];
            }
        }

        return null;
    }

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