package A3;

public class Pedido {
    private Endereco entrega;
        
    public Pedido( String rua,int numero ){
      entrega = new Endereco(rua, numero);
    }
    public int getNumeroEntrega(){
        return entrega.getNumero();
    }
    public String getRuaEntrega(){
        return entrega.getRua();
    }

    
}
