package rangoja;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CentralCobrancaTest {

    private Cliente ana;
    private CentralCobranca central;

    @BeforeEach
    void montarContexto() {
        ana = new Cliente("Ana Souza", "ana@furb.br", 20);
        central = new CentralCobranca();
    }

    private Pedido pedidoDeSessentaEQuatro() {
        Pedido pedido = new Pedido(ana);
        pedido.adicionarItem(new Prato("Xis Salada", 30.00, 'M'));
        pedido.adicionarItem(new Bebida("Refri", 6.00, 350, false));
        pedido.adicionarItem(new Sobremesa("Pudim", 8.00, 150));
        return pedido;
    }

    // ---- caso obrigatório ----

    @Test
    void pedidoMaisAssinaturaDeDozeMeses() {
        central.registrar(pedidoDeSessentaEQuatro());
        central.registrar(new AssinaturaClube(ana, 19.90, 12));
        assertEquals(266.98, central.calcularTotalAReceber(), 0.001);
    }

    // ---- casos extras ----

    @Test
    void registrarNuloLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> central.registrar(null));
    }

    @Test
    void centralVaziaTemTotalZeroEZeroCobrancas() {
        assertEquals(0.0, central.calcularTotalAReceber(), 0.001);
        assertEquals(0, central.getQuantidadeCobrancas());
    }

    @Test
    void relatorioTemUmaLinhaPorCobrancaETotalNoFim() {
        central.registrar(pedidoDeSessentaEQuatro());
        central.registrar(new AssinaturaClube(ana, 10.00, 3));
        String[] linhas = central.gerarRelatorio().split("\n");
        assertEquals(3, linhas.length);
        assertEquals("Valor a cobrar: R$ 64,00", linhas[0]);
        assertEquals("Valor a cobrar: R$ 30,00", linhas[1]);
        assertEquals("Total a receber: R$ 94,00", linhas[2]);
    }
}
