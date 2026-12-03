package rangoja;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AssinaturaClubeTest {

    private Cliente ana;

    @BeforeEach
    void montarContexto() {
        ana = new Cliente("Ana Souza", "ana@furb.br", 20);
    }

    @Test
    void menosDeDozeMesesSemDesconto() {
        AssinaturaClube a = new AssinaturaClube(ana, 20.00, 6);
        assertEquals(120.00, a.calcularValorCobrar(), 0.001);
    }

    @Test
    void dozeMesesGanhamQuinzePorCentoDeDesconto() {
        AssinaturaClube a = new AssinaturaClube(ana, 19.90, 12);
        assertEquals(202.98, a.calcularValorCobrar(), 0.001);
    }

    @Test
    void dadosInvalidosLancamExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new AssinaturaClube(null, 10.00, 3));
        assertThrows(IllegalArgumentException.class, () -> new AssinaturaClube(ana, 0, 3));
        assertThrows(IllegalArgumentException.class, () -> new AssinaturaClube(ana, 10.00, 0));
    }

    @Test
    void comprovanteDefaultUsaOValorACobrar() {
        AssinaturaClube a = new AssinaturaClube(ana, 10.00, 3);
        assertEquals("Valor a cobrar: R$ 30,00", a.gerarComprovante());
    }
}
