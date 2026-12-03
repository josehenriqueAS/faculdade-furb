import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {
    Cliente ana, beto;
    Prato xis;
    Bebida refri, chopp;
    Sobremesa pudim;

    @BeforeEach
    void preparar() {
        ana = new Cliente("Ana", "ana@furb.br", 20);
        beto = new Cliente("Beto", "beto@furb.br", 17);
        xis = new Prato("Xis Salada", 30, 'M');
        refri = new Bebida("Refri", 6, 350, false);
        chopp = new Bebida("Chopp", 12, 500, true);
        pudim = new Sobremesa("Pudim", 8, 150);
    }

    @Test
    void clienteObrigatorio() {
        assertThrows(IllegalArgumentException.class, () -> new Pedido(null));
    }

    @Test
    void totalComFrete() {
        Pedido p = new Pedido(ana);
        p.adicionarItem(new Prato("Xis", 30, 'M'));
        p.adicionarItem(refri);
        p.adicionarItem(pudim);
        assertEquals(64, p.calcularValorCobrar(), 0.001);
    }

    @Test
    void freteGratis() {
        Pedido p = new Pedido(ana);
        p.adicionarItem(new Prato("Xis", 40, 'G'), 2);
        assertEquals(128, p.calcularValorCobrar(), 0.001);
    }

    @Test
    void menorNaoPedeAlcool() {
        assertThrows(IllegalArgumentException.class, () -> new Pedido(beto).adicionarItem(chopp));
    }

    @Test
    void quantidadeZero() {
        assertThrows(IllegalArgumentException.class, () -> new Pedido(ana).adicionarItem(xis, 0));
    }

    @Test
    void finalizaVazio() {
        assertThrows(IllegalStateException.class, () -> new Pedido(ana).finalizar());
    }

    @Test
    void cashbackAoFinalizar() {
        Pedido p = new Pedido(ana);
        p.adicionarItem(new Prato("Xis", 30, 'M'));
        p.adicionarItem(refri);
        p.adicionarItem(pudim);
        p.finalizar();
        assertEquals(2.85, ana.getSaldoCashback(), 0.001);
    }

    @Test
    void numeroSequencial() {
        Pedido p1 = new Pedido(ana), p2 = new Pedido(ana);
        assertEquals(1, p2.getNumero() - p1.getNumero());
    }

    @Test
    void itemNulo() {
        assertThrows(IllegalArgumentException.class, () -> new Pedido(ana).adicionarItem(null));
    }

    @Test
    void naoAdicionaDepoisDeFinalizar() {
        Pedido p = new Pedido(ana);
        p.adicionarItem(xis);
        p.finalizar();
        assertThrows(IllegalStateException.class, () -> p.adicionarItem(refri));
    }

    @Test
    void quantidadeRepeteItem() {
        Pedido p = new Pedido(ana);
        p.adicionarItem(refri, 2);
        assertEquals(12, p.calcularSubtotal(), 0.001);
    }
}
