import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PL05PlaylistRemoverNaPosicaoTest {

    private Playlist playlist;
    private Musica primeira;
    private Musica segunda;
    private Musica terceira;

    @BeforeEach
    void prepararCenario() {
        Usuario dono = new Usuario("José", "jose@email.com");
        playlist = new Playlist("Favoritas", dono);

        primeira = new Musica("Primeira", "Artista A", 180);
        segunda = new Musica("Segunda", "Artista B", 200);
        terceira = new Musica("Terceira", "Artista C", 220);

        playlist.adicionar(primeira);
        playlist.adicionar(segunda);
        playlist.adicionar(terceira);
    }

    @Test
    @DisplayName("Remover posição válida reorganiza a playlist sem deixar buraco")
    void removerPosicaoValidaReorganizaPlaylist() {
        assertTrue(playlist.removerNaPosicao(1));

        assertEquals(2, playlist.getQuantidade());
        assertEquals(primeira, playlist.getNaPosicao(0));
        assertEquals(terceira, playlist.getNaPosicao(1));
    }

    @Test
    @DisplayName("Remover a primeira posição faz a música seguinte assumir seu lugar")
    void removerPrimeiraPosicaoReorganizaPlaylist() {
        assertTrue(playlist.removerNaPosicao(0));

        assertEquals(2, playlist.getQuantidade());
        assertEquals(segunda, playlist.getNaPosicao(0));
        assertEquals(terceira, playlist.getNaPosicao(1));
    }

    @Test
    @DisplayName("Índice negativo deve lançar IndexOutOfBoundsException")
    void indiceNegativoDeveLancarExcecao() {
        assertThrows(
                IndexOutOfBoundsException.class,
                () -> playlist.removerNaPosicao(-1)
        );
    }

    @Test
    @DisplayName("Índice além da quantidade deve lançar IndexOutOfBoundsException")
    void indiceAlemDaQuantidadeDeveLancarExcecao() {
        assertThrows(
                IndexOutOfBoundsException.class,
                () -> playlist.removerNaPosicao(3)
        );
    }
}
