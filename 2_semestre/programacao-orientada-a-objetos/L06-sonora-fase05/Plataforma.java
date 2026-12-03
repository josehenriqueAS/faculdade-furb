import java.util.ArrayList;

public class Plataforma {

    private final ArrayList<Musica> musicas;
    private final ArrayList<Usuario> usuarios;

    public Plataforma() {
        musicas = new ArrayList<>();
        usuarios = new ArrayList<>();
    }

    public boolean cadastrarMusica(Musica musica) {
        if (musica == null) {
            return false;
        }
        return musicas.add(musica);
    }

    public boolean cadastrarUsuario(Usuario usuario) {
        if (usuario == null) {
            return false;
        }
        return usuarios.add(usuario);
    }

    public Usuario getUsuarioNaPosicao(int indice) {
        return usuarios.get(indice);
    }

    public Usuario buscarUsuarioPorId(int id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }
        return null;
    }

    public Musica buscarMusicaPorId(int id) {
        for (Musica musica : musicas) {
            if (musica.getId() == id) {
                return musica;
            }
        }
        return null;
    }

    public Musica buscarMusica(String titulo) {
        if (titulo == null) {
            return null;
        }

        for (Musica musica : musicas) {
            if (musica.getTitulo().equalsIgnoreCase(titulo)) {
                return musica;
            }
        }
        return null;
    }

    public int getTotalMusicas() {
        return musicas.size();
    }

    public int getTotalUsuarios() {
        return usuarios.size();
    }
}
