package rangoja;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SobremesaTest {

    private Sobremesa pudim;

    @BeforeEach
    void montarContexto() {
        pudim = new Sobremesa("Pudim", 8.00, 150);
    }

    // ---- caso obrigatório ----

    @Test
    void pudimDeCentoECinquentaGramas() {
        assertEquals(12.00, pudim.calcularPreco(), 0.001);
    }

    // ---- casos extras ----

    @Test
    void pesoNaoPositivoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new Sobremesa("Pudim", 8.00, 0));
        assertThrows(IllegalArgumentException.class, () -> new Sobremesa("Pudim", 8.00, -50));
    }

    @Test
    void cemGramasCustamOPrecoBase() {
        assertEquals(8.00, new Sobremesa("Pudim", 8.00, 100).calcularPreco(), 0.001);
    }

    @Test
    void toStringAcrescentaOPeso() {
        assertEquals("Pudim - R$ 12,00 (150 g)", pudim.toString());
    }
}
