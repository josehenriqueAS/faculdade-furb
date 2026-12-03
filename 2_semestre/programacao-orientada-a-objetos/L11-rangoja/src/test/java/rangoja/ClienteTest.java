package rangoja;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ClienteTest {

    private Cliente ana;

    @BeforeEach
    void montarContexto() {
        ana = new Cliente("Ana Souza", "ana@furb.br", 20);
    }

    // ---- casos obrigatórios ----

    @Test
    void idadeNegativaLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> new Cliente("Ana", "ana@furb.br", -1));
    }

    @Test
    void emailSemArrobaLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> new Cliente("Ana", "ana.furb.br", 20));
    }

    @Test
    void indicadoraRecebeDezDeCashback() {
        new Cliente("Beto", "beto@furb.br", 17, ana);
        assertEquals(10.00, ana.getSaldoCashback(), 0.001);
    }

    @Test
    void usarMaisQueOSaldoLancaSaldoInsuficiente() {
        ana.creditarCashback(10.00);
        assertThrows(SaldoInsuficienteException.class, () -> ana.usarCashback(15.00));
    }

    @Test
    void emailIgnoraMaiusculasNoEquals() {
        Cliente outra = new Cliente("Outra Ana", "ANA@FURB.BR", 30);
        assertTrue(ana.equals(outra));
    }

    // ---- casos extras ----

    @Test
    void mensagemDeSaldoInsuficienteInformaSaldoEValor() {
        ana.creditarCashback(4.00);
        SaldoInsuficienteException e = assertThrows(SaldoInsuficienteException.class,
                () -> ana.usarCashback(10.00));
        assertEquals("Saldo insuficiente: disponível R$ 4,00, solicitado R$ 10,00", e.getMessage());
    }

    @Test
    void usarCashbackComSaldoDescontaDoSaldo() throws SaldoInsuficienteException {
        ana.creditarCashback(10.00);
        ana.usarCashback(4.00);
        assertEquals(6.00, ana.getSaldoCashback(), 0.001);
    }

    @Test
    void nomeNuloOuVazioLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new Cliente(null, "a@b.c", 20));
        assertThrows(IllegalArgumentException.class, () -> new Cliente("", "a@b.c", 20));
    }

    @Test
    void indicadorNuloLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> new Cliente("Beto", "beto@furb.br", 17, null));
    }

    @Test
    void valoresNaoPositivosLancamExcecao() {
        assertThrows(IllegalArgumentException.class, () -> ana.creditarCashback(0));
        assertThrows(IllegalArgumentException.class, () -> ana.usarCashback(-1));
    }

    @Test
    void maioridadeComecaEmDezoitoAnos() {
        assertTrue(new Cliente("A", "a@b.c", 18).isMaiorDeIdade());
        assertFalse(new Cliente("B", "b@b.c", 17).isMaiorDeIdade());
    }

    @Test
    void idadeLimiteZeroECentoEVinteSaoValidas() {
        assertDoesNotThrow(() -> new Cliente("A", "a@b.c", 0));
        assertDoesNotThrow(() -> new Cliente("A", "a@b.c", 120));
        assertThrows(IllegalArgumentException.class, () -> ana.setIdade(121));
    }

    @Test
    void novoClienteComecaComSaldoZeradoEToStringFormatado() {
        assertEquals(0.0, ana.getSaldoCashback(), 0.001);
        assertEquals("Ana Souza ana@furb.br", ana.toString());
    }
}
