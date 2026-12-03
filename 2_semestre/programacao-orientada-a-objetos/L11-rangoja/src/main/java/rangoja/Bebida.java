package rangoja;

public class Bebida extends ItemCardapio {

    private int volumeML;
    private boolean alcoolica;

    public Bebida(String nome, double precoBase, int volumeML, boolean alcoolica) {
        super(nome, precoBase);
        validarPositivo(volumeML);
        this.volumeML = volumeML;
        this.alcoolica = alcoolica;
    }

    public int getVolumeML() {
        return volumeML;
    }

    public boolean isAlcoolica() {
        return alcoolica;
    }

    @Override
    public double calcularPreco() {
        return alcoolica ? getPrecoBase() + 3.0 : getPrecoBase();
    }

    @Override
    public String toString() {
        return super.toString() + " (" + volumeML + " ml)" + (alcoolica ? " [alcoólica]" : "");
    }
}
