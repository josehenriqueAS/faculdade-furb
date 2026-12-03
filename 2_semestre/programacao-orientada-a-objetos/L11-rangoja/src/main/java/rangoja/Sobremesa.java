package rangoja;

public class Sobremesa extends ItemCardapio {

    private int pesoGramas;

    /** O preço base de uma sobremesa é o preço de 100 g. */
    public Sobremesa(String nome, double precoPor100g, int pesoGramas) {
        super(nome, precoPor100g);
        validarPositivo(pesoGramas);
        this.pesoGramas = pesoGramas;
    }

    public int getPesoGramas() {
        return pesoGramas;
    }

    @Override
    public double calcularPreco() {
        return getPrecoBase() * pesoGramas / 100.0;
    }

    @Override
    public String toString() {
        return super.toString() + " (" + pesoGramas + " g)";
    }
}
