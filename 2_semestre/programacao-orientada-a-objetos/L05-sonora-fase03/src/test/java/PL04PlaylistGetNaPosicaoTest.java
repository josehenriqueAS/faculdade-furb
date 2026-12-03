import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PL04PlaylistGetNaPosicaoTest {

    private Playlist playlist;
    private Musica primeira;
    private Musica segunda;

    @BeforeEach
    void prepararCenario() {
        Usuario dono = new Usuario("José", "jose@email.com");
        playlist = new Playlist("Favoritas", dono);

        primeira = new Musica("Primeira", "Artista A", 180);
        segunda = new Musica("Segunda", "Artista B", 200);

        playlist.adicionar(primeira);
        playlist.adicionar(segunda);
    }

    @Test
    @DisplayName("Posição válida devolve a música correta")
    void posicaoValidaDevolveMusicaCorreta() {
        assertEquals(segunda, playlist.getNaPosicao(1));
    }

    @Test
    @DisplayName("Índice negativo deve lançar IndexOutOfBoundsException")
    void indiceNegativoDeveLancarExcecao() {
        assertThrows(
                IndexOutOfBoundsException.class,
                () -> playlist.getNaPosicao(-1)
        );
    }

    @Test
    @DisplayName("Índice além da quantidade deve lançar IndexOutOfBoundsException")
    void indiceAlemDaQuantidadeDeveLancarExcecao() {
        assertThrows(
                IndexOutOfBoundsException.class,
                () -> playlist.getNaPosicao(2)
        );
    }
}
