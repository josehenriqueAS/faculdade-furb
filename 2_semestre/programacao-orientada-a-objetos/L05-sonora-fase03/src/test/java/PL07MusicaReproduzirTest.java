import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PL07MusicaReproduzirTest {

    private Musica musica;

    @BeforeEach
    void prepararCenario() {
        musica = new Musica("Bohemian Rhapsody", "Queen", 355);
    }

    @Test
    @DisplayName("Música nova começa com zero reproduções")
    void musicaNovaComecaComZeroReproducoes() {
        assertEquals(0, musica.getReproducoes());
    }

    @Test
    @DisplayName("Uma chamada de reproduzir aumenta o contador em um")
    void umaChamadaAumentaContadorEmUm() {
        musica.reproduzir();

        assertEquals(1, musica.getReproducoes());
    }

    @Test
    @DisplayName("Cada nova chamada de reproduzir aumenta novamente o contador em um")
    void variasChamadasAumentamUmaPorVez() {
        musica.reproduzir();
        assertEquals(1, musica.getReproducoes());

        musica.reproduzir();
        assertEquals(2, musica.getReproducoes());

        musica.reproduzir();
        assertEquals(3, musica.getReproducoes());
    }
}
