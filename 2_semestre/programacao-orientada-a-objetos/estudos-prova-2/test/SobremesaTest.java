import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class SobremesaTest {
    @Test
    void pudimCentoECinquenta() {
        assertEquals(12, new Sobremesa("Pudim", 8, 150).calcularPreco(), 0.001);
    }

    @Test
    void pesoZero() {
        assertThrows(IllegalArgumentException.class, () -> new Sobremesa("Pudim", 8, 0));
    }

    @Test
    void pesoNegativo() {
        assertThrows(IllegalArgumentException.class, () -> new Sobremesa("Pudim", 8, -1));
    }

    @Test
    void pesoDuzentos() {
        assertEquals(16, new Sobremesa("Pudim", 8, 200).calcularPreco(), 0.001);
    }

    @Test
    void textoMostraPeso() {
        assertTrue(new Sobremesa("Pudim", 8, 150).toString().contains("150 g"));
    }
}
