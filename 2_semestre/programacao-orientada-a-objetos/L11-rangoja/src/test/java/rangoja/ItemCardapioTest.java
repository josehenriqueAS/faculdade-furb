package rangoja;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ItemCardapioTest {

    /** Subclasse mínima só para testar a classe abstrata. */
    private static class ItemFake extends ItemCardapio {
        ItemFake(String nome, double precoBase) {
            super(nome, precoBase);
        }

        @Override
        public double calcularPreco() {
            return getPrecoBase();
        }
    }

    private ItemCardapio item;

    @BeforeEach
    void montarContexto() {
        item = new ItemFake("Item", 50.00);
    }

    @Test
    void precoBaseNaoPositivoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new ItemFake("Item", 0));
        assertThrows(IllegalArgumentException.class, () -> new ItemFake("Item", -5));
    }

    @Test
    void nomeNuloOuVazioLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new ItemFake(null, 10));
        assertThrows(IllegalArgumentException.class, () -> new ItemFake(" ", 10));
    }

    @Test
    void descontoDeVintePorCentoSobreOPrecoCalculado() {
        assertEquals(40.00, item.calcularPrecoComDesconto(20), 0.001);
    }

    @Test
    void descontoZeroECemSaoValidos() {
        assertEquals(50.00, item.calcularPrecoComDesconto(0), 0.001);
        assertEquals(0.00, item.calcularPrecoComDesconto(100), 0.001);
    }

    @Test
    void descontoForaDoIntervaloLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> item.calcularPrecoComDesconto(-1));
        assertThrows(IllegalArgumentException.class, () -> item.calcularPrecoComDesconto(100.1));
    }

    @Test
    void setPrecoBaseValidaOValor() {
        item.setPrecoBase(60.00);
        assertEquals(60.00, item.getPrecoBase(), 0.001);
        assertThrows(IllegalArgumentException.class, () -> item.setPrecoBase(0));
    }

    @Test
    void toStringMostraNomeEPrecoComDuasCasas() {
        assertEquals("Item - R$ 50,00", item.toString());
    }
}
