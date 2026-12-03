import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {
    Cliente ana;

    @BeforeEach
    void preparar() {
        ana = new Cliente("Ana", "ana@furb.br", 20);
    }

    @Test
    void idadeNegativa() {
        assertThrows(IllegalArgumentException.class, () -> new Cliente("A", "a@b", -1));
    }

    @Test
    void idadeAcimaDoLimite() {
        assertThrows(IllegalArgumentException.class, () -> new Cliente("A", "a@b", 121));
    }

    @Test
    void emailSemArroba() {
        assertThrows(IllegalArgumentException.class, () -> new Cliente("A", "ab.com", 20));
    }

    @Test
    void nomeVazio() {
        assertThrows(IllegalArgumentException.class, () -> new Cliente(" ", "a@b", 20));
    }

    @Test
    void indicadoCreditaDez() {
        new Cliente("Beto", "b@b", 17, ana);
        assertEquals(10, ana.getSaldoCashback(), 0.001);
    }

    @Test
    void indicadorNulo() {
        assertThrows(IllegalArgumentException.class, () -> new Cliente("B", "b@b", 17, null));
    }

    @Test
    void cashbackInsuficiente() {
        ana.creditarCashback(10);
        assertThrows(SaldoInsuficienteException.class, () -> ana.usarCashback(15));
    }

    @Test
    void emailsIgnoramMaiusculas() {
        assertEquals(ana, new Cliente("Outra", "ANA@FURB.BR", 30));
    }

    @Test
    void usaCashback() {
        ana.creditarCashback(10);
        assertDoesNotThrow(() -> ana.usarCashback(4));
        assertEquals(6, ana.getSaldoCashback(), 0.001);
    }

    @Test
    void toStringFormato() {
        assertEquals("Ana <ana@furb.br>", ana.toString());
    }
}
