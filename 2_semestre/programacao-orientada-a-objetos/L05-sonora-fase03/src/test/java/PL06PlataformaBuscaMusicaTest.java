import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PL06PlataformaBuscaMusicaTest {

    private Plataforma plataforma;
    private Musica primeira;
    private Musica segunda;

    @BeforeEach
    void prepararCenario() {
        plataforma = new Plataforma();

        primeira = new Musica("Bohemian Rhapsody", "Queen", 355);
        segunda = new Musica("Imagine", "John Lennon", 183);

        plataforma.cadastrarMusica(primeira);
        plataforma.cadastrarMusica(segunda);
    }

    @Test
    @DisplayName("Buscar por título cadastrado devolve a música correta")
    void buscarPorTituloCadastrado() {
        assertEquals(
                primeira,
                plataforma.buscarMusica("Bohemian Rhapsody")
        );
    }

    @Test
    @DisplayName("Buscar por ID cadastrado devolve a música correta")
    void buscarPorIdCadastrado() {
        assertEquals(
                segunda,
                plataforma.buscarMusicaPorId(segunda.getId())
        );
    }

    @Test
    @DisplayName("Buscar por título inexistente retorna null")
    void buscarPorTituloInexistente() {
        assertNull(plataforma.buscarMusica("Música inexistente"));
    }

    @Test
    @DisplayName("Buscar por ID inexistente retorna null")
    void buscarPorIdInexistente() {
        assertNull(plataforma.buscarMusicaPorId(-999));
    }
}
