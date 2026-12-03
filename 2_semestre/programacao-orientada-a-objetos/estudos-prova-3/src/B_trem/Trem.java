package B_trem;

public class Trem {
    private String linha;
    private int capacidade;
    private int passageiros;

    public Trem(String linha, int capacidade, int passageiros) {
        this.linha = linha;
        this.capacidade = capacidade;
        this.passageiros = passageiros;
    }

    public String getLinha() { return linha; }
    public int getCapacidade() { return capacidade; }
    public int getPassageiros() { return passageiros; }

    // taxa de ocupação em %
    public double getOcupacao() {
        return passageiros * 100.0 / capacidade;
    }

    public String toString() {
        return "Linha " + linha + " - " + passageiros + "/" + capacidade
               + " passageiros (" + String.format("%.1f", getOcupacao()) + "% de ocupação)";
    }
}
