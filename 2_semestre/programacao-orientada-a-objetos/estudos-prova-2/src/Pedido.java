import java.util.ArrayList;
import java.util.List;

public class Pedido implements Cobravel {
    public static final double TAXA_ENTREGA = 7.0;
    public static final double VALOR_FRETE_GRATIS = 100.0;
    private static int proximoNumero = 1;
    private final int numero;
    private final Cliente cliente;
    private final List<ItemCardapio> itens = new ArrayList<>();
    private boolean finalizado;

    public Pedido(Cliente cliente) {
        if (cliente == null) 
            throw new IllegalArgumentException("Pedido precisa de um cliente.");
        this.cliente = cliente; this.numero = proximoNumero++;
    }

    public int getNumero() { 
        return numero; 
    }

    public Cliente getCliente() { 
        return cliente; 
    }

    public boolean isFinalizado() {
         return finalizado; 
        }

    public void adicionarItem(ItemCardapio item) {
        if (item == null) 
            throw new IllegalArgumentException("Item não pode ser nulo.");

        if (finalizado) 
            throw new IllegalStateException("Pedido já finalizado.");
        
        if (item instanceof Bebida && ((Bebida) item).isAlcoolica() && !cliente.isMaiorDeIdade())
            throw new IllegalArgumentException("Cliente menor de idade não pode pedir bebida alcoólica.");

        itens.add(item);
    }
    public void adicionarItem(ItemCardapio item, int quantidade) {
        if (quantidade < 1) 
            throw new IllegalArgumentException("Quantidade deve ser pelo menos 1.");

        for (int i = 0; i < quantidade; i++) adicionarItem(item);
    }
    public int getQuantidadeItens() { 
        return itens.size(); 
    }

    public double calcularSubtotal() { 
        double total = 0; for (ItemCardapio item : itens) total += item.calcularPreco(); return total; 
    }

    @Override 
    public double calcularValorCobrar() { 
        double subtotal = calcularSubtotal(); return subtotal + (subtotal >= VALOR_FRETE_GRATIS ? 0 : TAXA_ENTREGA); 
    }

    public void finalizar() {
        if (finalizado) 
            throw new IllegalStateException("Pedido já finalizado.");

        if (itens.isEmpty()) 
            throw new IllegalStateException("Não é possível finalizar pedido sem itens.");

        cliente.creditarCashback(calcularSubtotal() * 0.05);

        finalizado = true;
    }

    public static int getTotalPedidosCriados() { 
        return proximoNumero - 1; 
    }
}
