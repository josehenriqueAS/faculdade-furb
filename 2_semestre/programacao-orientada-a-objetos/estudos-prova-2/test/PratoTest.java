import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class PratoTest {
    @Test
    void tamanhoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new Prato("Xis", 30, 'X'));
    }

    @Test
    void tamanhoMDesconto() {
        assertEquals(35.1, new Prato("Xis", 30, 'M').calcularPrecoComDesconto(10), 0.001);
    }

    @Test
    void descontoAcimaCem() {
        assertThrows(IllegalArgumentException.class, () -> new Prato("Xis", 30, 'P').calcularPrecoComDesconto(120));
    }

    @Test
    void tamanhoG() {
        assertEquals(48, new Prato("Xis", 30, 'G').calcularPreco(), 0.001);
    }

    @Test
    void precoBaseInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new Prato("Xis", 0, 'P'));
    }
}
