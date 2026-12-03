import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PL01MusicaDuracaoFormatadaTest {

    @Test
    @DisplayName("Duração com minutos e segundos")
    void duracaoComMinutosESegundos() {
        Musica musica = new Musica("Teste", "Artista", 125);

        assertEquals("02:05", musica.getDuracaoFormatada());
    }

    @Test
    @DisplayName("Duração redonda em minutos")
    void duracaoRedondaEmMinutos() {
        Musica musica = new Musica("Teste", "Artista", 90);

        assertEquals("01:30", musica.getDuracaoFormatada());
    }

    @Test
    @DisplayName("Menos de um minuto, com zero à esquerda")
    void menosDeUmMinutoComZeroAEsquerda() {
        Musica musica = new Musica("Teste", "Artista", 5);

        assertEquals("00:05", musica.getDuracaoFormatada());
    }

    @Test
    @DisplayName("Dois dígitos nos minutos")
    void doisDigitosNosMinutos() {
        Musica musica = new Musica("Teste", "Artista", 600);

        assertEquals("10:00", musica.getDuracaoFormatada());
    }

    @Test
    @DisplayName("Valor logo abaixo de dez minutos")
    void valorLogoAbaixoDeDezMinutos() {
        Musica musica = new Musica("Teste", "Artista", 599);

        assertEquals("09:59", musica.getDuracaoFormatada());
    }
}
