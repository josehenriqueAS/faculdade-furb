package rangoja;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PratoTest {

    private Prato pratoM;

    @BeforeEach
    void montarContexto() {
        pratoM = new Prato("Xis Salada", 30.00, 'M');
    }

    // ---- casos obrigatórios ----

    @Test
    void tamanhoInvalidoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new Prato("Xis", 30.00, 'X'));
    }

    @Test
    void pratoMComDezPorCentoDeDesconto() {
        assertEquals(35.10, pratoM.calcularPrecoComDesconto(10), 0.001);
    }

    @Test
    void descontoDeCentoEVintePorCentoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> pratoM.calcularPrecoComDesconto(120));
    }

    // ---- casos extras ----

    @Test
    void precosPorTamanho() {
        assertEquals(30.00, new Prato("Xis", 30.00, 'P').calcularPreco(), 0.001);
        assertEquals(39.00, pratoM.calcularPreco(), 0.001);
        assertEquals(48.00, new Prato("Xis", 30.00, 'G').calcularPreco(), 0.001);
    }

    @Test
    void toStringAcrescentaOTamanho() {
        assertEquals("Xis Salada - R$ 39,00 (tamanho M)", pratoM.toString());
    }

    @Test
    void tamanhoEmMinusculoEInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new Prato("Xis", 30.00, 'm'));
    }

    @Test
    void precoBaseNegativoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new Prato("Xis", -1, 'P'));
    }
}
