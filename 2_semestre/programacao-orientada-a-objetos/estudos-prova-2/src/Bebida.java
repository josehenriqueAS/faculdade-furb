public class Bebida extends ItemCardapio {
    private int volumeMl;
    private boolean alcoolica;

    public Bebida(String nome, double precoBase, int volumeMl, boolean alcoolica) {
        super(nome, precoBase);
        if (volumeMl <= 0) 
            throw new IllegalArgumentException("Volume deve ser positivo.");
        this.volumeMl = volumeMl; this.alcoolica = alcoolica;
    }

    public int getVolumeMl() {
         return volumeMl; 
        }

    public boolean isAlcoolica() { 
        return alcoolica; 
    }

    @Override
     public double calcularPreco() {
         return getPrecoBase() + (alcoolica ? 3.0 : 0.0);
         }

    @Override
     public String toString() {
         return super.toString() + " (" + volumeMl + " ml)" + (alcoolica ? " [alcoólica]" : ""); 
        }
}
