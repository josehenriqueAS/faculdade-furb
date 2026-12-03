import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PL03PlaylistAdicionarTest {

    private Playlist playlist;

    @BeforeEach
    void prepararCenario() {
        Usuario dono = new Usuario("José", "jose@email.com");
        playlist = new Playlist("Favoritas", dono);
    }

    @Test
    @DisplayName("Adicionar uma música com espaço retorna true e aumenta a quantidade")
    void adicionarUmaMusicaComEspaco() {
        Musica musica = new Musica("Música 1", "Artista", 180);

        boolean adicionou = playlist.adicionar(musica);

        assertTrue(adicionou);
        assertEquals(1, playlist.getQuantidade());
    }

    @Test
    @DisplayName("Adicionar várias músicas enquanto há espaço mantém todas na playlist")
    void adicionarVariasMusicasComEspaco() {
        for (int i = 1; i <= 3; i++) {
            Musica musica = new Musica("Música " + i, "Artista", 180);
            assertTrue(playlist.adicionar(musica));
        }

        assertEquals(3, playlist.getQuantidade());
    }

    @Test
    @DisplayName("Adicionar além da capacidade retorna false e não aumenta a quantidade")
    void adicionarAlemDaCapacidade() {
        for (int i = 1; i <= 100; i++) {
            Musica musica = new Musica("Música " + i, "Artista", 180);
            assertTrue(playlist.adicionar(musica));
        }

        Musica excedente = new Musica("Excedente", "Artista", 180);

        assertFalse(playlist.adicionar(excedente));
        assertEquals(100, playlist.getQuantidade());
    }
}
