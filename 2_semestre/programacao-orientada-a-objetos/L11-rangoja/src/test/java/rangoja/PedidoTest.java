package rangoja;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PedidoTest {

    private Cliente ana;
    private Cliente beto;
    private Prato xisM;
    private Bebida refri;
    private Bebida chopp;
    private Sobremesa pudim;

    @BeforeEach
    void montarContexto() {
        ana = new Cliente("Ana Souza", "ana@furb.br", 20);
        beto = new Cliente("Beto Lima", "beto@furb.br", 17);
        xisM = new Prato("Xis Salada", 30.00, 'M');
        refri = new Bebida("Refri", 6.00, 350, false);
        chopp = new Bebida("Chopp", 12.00, 500, true);
        pudim = new Sobremesa("Pudim", 8.00, 150);
    }

    // ---- casos obrigatórios ----

    @Test
    void subtotalTaxaETotalDoPedidoMisto() {
        Pedido pedido = new Pedido(ana);
        pedido.adicionarItem(xisM);
        pedido.adicionarItem(refri);
        pedido.adicionarItem(pudim);
        assertEquals(57.00, pedido.calcularSubtotal(), 0.001);
        assertEquals(7.00, pedido.calcularTaxaEntrega(), 0.001);
        assertEquals(64.00, pedido.calcularValorCobrar(), 0.001);
    }

    @Test
    void doisXisTamanhoGTemFreteGratis() {
        Pedido pedido = new Pedido(ana);
        pedido.adicionarItem(new Prato("Xis", 40.00, 'G'), 2);
        assertEquals(0.00, pedido.calcularTaxaEntrega(), 0.001);
        assertEquals(128.00, pedido.calcularValorCobrar(), 0.001);
    }

    @Test
    void menorDeIdadeNaoAdicionaChopp() {
        Pedido pedido = new Pedido(beto);
        assertThrows(IllegalArgumentException.class, () -> pedido.adicionarItem(chopp));
    }

    @Test
    void quantidadeZeroLancaExcecao() {
        Pedido pedido = new Pedido(ana);
        assertThrows(IllegalArgumentException.class, () -> pedido.adicionarItem(xisM, 0));
    }

    @Test
    void finalizarSemItensLancaIllegalState() {
        Pedido pedido = new Pedido(ana);
        assertThrows(IllegalStateException.class, pedido::finalizar);
    }

    @Test
    void finalizarCreditaCincoPorCentoDoSubtotal() {
        Pedido pedido = new Pedido(ana);
        pedido.adicionarItem(xisM);
        pedido.adicionarItem(refri);
        pedido.adicionarItem(pudim);
        double antes = ana.getSaldoCashback();
        pedido.finalizar();
        assertEquals(2.85, ana.getSaldoCashback() - antes, 0.001);
        assertTrue(pedido.isFinalizado());
    }

    @Test
    void pedidosEmSequenciaTemNumerosConsecutivos() {
        // proximoNumero é static: compara a diferença, não o valor absoluto
        Pedido primeiro = new Pedido(ana);
        Pedido segundo = new Pedido(ana);
        assertEquals(1, segundo.getNumero() - primeiro.getNumero());
    }

    // ---- casos extras ----

    @Test
    void totalDePedidosCriadosAumentaACadaPedido() {
        int antes = Pedido.getTotalPedidosCriados();
        new Pedido(ana);
        new Pedido(beto);
        assertEquals(2, Pedido.getTotalPedidosCriados() - antes);
    }

    @Test
    void pedidoSemClienteLancaExcecaoENaoConsomeNumero() {
        int antes = Pedido.getTotalPedidosCriados();
        assertThrows(IllegalArgumentException.class, () -> new Pedido(null));
        assertEquals(antes, Pedido.getTotalPedidosCriados());
    }

    @Test
    void itemNuloLancaExcecao() {
        Pedido pedido = new Pedido(ana);
        assertThrows(IllegalArgumentException.class, () -> pedido.adicionarItem(null));
    }

    @Test
    void adicionarEmPedidoFinalizadoLancaIllegalState() {
        Pedido pedido = new Pedido(ana);
        pedido.adicionarItem(xisM);
        pedido.finalizar();
        assertThrows(IllegalStateException.class, () -> pedido.adicionarItem(refri));
        assertThrows(IllegalStateException.class, pedido::finalizar);
    }

    @Test
    void maiorDeIdadePodeAdicionarChopp() {
        Pedido pedido = new Pedido(ana);
        pedido.adicionarItem(chopp);
        assertEquals(1, pedido.getQuantidadeItens());
    }

    @Test
    void freteGratisComecaNoValorExatoDeCem() {
        Pedido pedido = new Pedido(ana);
        pedido.adicionarItem(new Prato("Xis", 100.00, 'P'));
        assertEquals(0.00, pedido.calcularTaxaEntrega(), 0.001);
    }

    @Test
    void quantidadeAdicionaOMesmoItemVariasVezes() {
        Pedido pedido = new Pedido(ana);
        pedido.adicionarItem(refri, 3);
        assertEquals(3, pedido.getQuantidadeItens());
        assertEquals(18.00, pedido.calcularSubtotal(), 0.001);
    }
}
