import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PL02MusicaConstrutorTest {

    @Test
    @DisplayName("Título vazio deve ser rejeitado")
    void tituloVazioDeveSerRejeitado() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Musica("", "Queen", 355)
        );
    }

    @Test
    @DisplayName("Título nulo deve ser rejeitado")
    void tituloNuloDeveSerRejeitado() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Musica(null, "Queen", 355)
        );
    }

    @Test
    @DisplayName("Artista vazio deve ser rejeitado")
    void artistaVazioDeveSerRejeitado() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Musica("Bohemian Rhapsody", "", 355)
        );
    }

    @Test
    @DisplayName("Duração zero deve ser rejeitada")
    void duracaoZeroDeveSerRejeitada() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Musica("Bohemian Rhapsody", "Queen", 0)
        );
    }

    @Test
    @DisplayName("Duração negativa deve ser rejeitada")
    void duracaoNegativaDeveSerRejeitada() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Musica("Bohemian Rhapsody", "Queen", -10)
        );
    }

    @Test
    @DisplayName("Dados válidos criam a música")
    void dadosValidosCriamAMusica() {
        Musica musica = new Musica("Bohemian Rhapsody", "Queen", 355);

        assertNotNull(musica);
        assertTrue(musica.getId() > 0);
    }
}
