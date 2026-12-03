import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class AssinaturaClubeTest {
    Cliente c = new Cliente("Ana", "ana@furb.br", 20);

    @Test
    void descontoAnual() {
        assertEquals(202.98, new AssinaturaClube(c, 19.90, 12).calcularValorCobrar(), 0.001);
    }

    @Test
    void semDescontoMenosDozeMeses() {
        assertEquals(39.8, new AssinaturaClube(c, 19.9, 2).calcularValorCobrar(), 0.001);
    }

    @Test
    void clienteNulo() {
        assertThrows(IllegalArgumentException.class, () -> new AssinaturaClube(null, 10, 1));
    }

    @Test
    void valorMensalInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new AssinaturaClube(c, 0, 1));
    }

    @Test
    void mesesInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new AssinaturaClube(c, 10, 0));
    }
}
