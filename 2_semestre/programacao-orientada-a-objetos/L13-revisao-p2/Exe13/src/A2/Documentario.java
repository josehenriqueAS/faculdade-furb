package A2;

public class Documentario extends Midia implements Legendavel{
    
    public Documentario(String descricao, double precoBase) {
        super(descricao, precoBase);
      
    }

    @Override
    public double calcularCustoLegenda() {
        return calcularPreco() * 0.10;
    }
    

    @Override
    public double calcularPreco() {
       return getPrecoBase();
    }

    
}
