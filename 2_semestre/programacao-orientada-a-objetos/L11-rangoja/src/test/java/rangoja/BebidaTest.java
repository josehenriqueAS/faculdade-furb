package rangoja;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BebidaTest {

    private Bebida chopp;
    private Bebida refri;

    @BeforeEach
    void montarContexto() {
        chopp = new Bebida("Chopp", 12.00, 500, true);
        refri = new Bebida("Refri", 6.00, 350, false);
    }

    // ---- caso obrigatório ----

    @Test
    void choppAlcoolicoCustaTresReaisAMais() {
        assertEquals(15.00, chopp.calcularPreco(), 0.001);
    }

    // ---- casos extras ----

    @Test
    void bebidaSemAlcoolCustaOPrecoBase() {
        assertEquals(6.00, refri.calcularPreco(), 0.001);
    }

    @Test
    void volumeNaoPositivoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new Bebida("Agua", 3.00, 0, false));
        assertThrows(IllegalArgumentException.class, () -> new Bebida("Agua", 3.00, -100, false));
    }

    @Test
    void toStringComVolumeEMarcacaoAlcoolica() {
        assertEquals("Chopp - R$ 15,00 (500 ml) [alcoólica]", chopp.toString());
        assertEquals("Refri - R$ 6,00 (350 ml)", refri.toString());
    }
}
