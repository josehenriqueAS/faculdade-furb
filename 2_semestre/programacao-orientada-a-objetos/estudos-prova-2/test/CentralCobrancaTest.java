import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class CentralCobrancaTest {
    @Test
    void somaPedidoEAssinatura() {
        Cliente c = new Cliente("Ana", "ana@furb.br", 20);
        Pedido p = new Pedido(c);
        p.adicionarItem(new Prato("Xis", 30, 'M'));
        p.adicionarItem(new Bebida("Refri", 6, 350, false));
        p.adicionarItem(new Sobremesa("Pudim", 8, 150));
        CentralCobranca cc = new CentralCobranca();
        cc.registrar(p);
        cc.registrar(new AssinaturaClube(c, 19.90, 12));
        assertEquals(266.98, cc.calcularTotalAReceber(), 0.001);
    }

    @Test
    void naoAceitaNulo() {
        assertThrows(IllegalArgumentException.class, () -> new CentralCobranca().registrar(null));
    }

    @Test
    void quantidadeRegistros() {
        CentralCobranca cc = new CentralCobranca();
        cc.registrar(new AssinaturaClube(new Cliente("A", "a@b", 20), 10, 1));
        assertEquals(1, cc.getQuantidadeCobrancas());
    }

    @Test
    void relatorioTemTotal() {
        CentralCobranca cc = new CentralCobranca();
        cc.registrar(new AssinaturaClube(new Cliente("A", "a@b", 20), 10, 1));
        assertTrue(cc.gerarRelatorio().contains("Total a receber: R$ 10,00"));
    }

    @Test
    void comprovanteInterface() {
        Cobravel c = new AssinaturaClube(new Cliente("A", "a@b", 20), 64, 1);
        assertEquals("Valor a cobrar: R$ 64,00", c.gerarComprovante());
    }
}
