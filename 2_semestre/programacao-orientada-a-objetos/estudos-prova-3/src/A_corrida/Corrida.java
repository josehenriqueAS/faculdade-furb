package A_corrida;

import java.io.Serializable;

public class Corrida implements Serializable {
    private String descricao;
    private double distancia; // km
    private double tempo;     // minutos

    public Corrida(String descricao, double distancia, double tempo) {
        this.descricao = descricao;
        this.distancia = distancia;
        this.tempo = tempo;
    }

    public String getDescricao() { return descricao; }
    public double getDistancia() { return distancia; }
    public double getTempo() { return tempo; }

    // pace = minutos por km
    public double getPace() {
        return tempo / distancia;
    }

    public String toString() {
        return descricao + " - " + distancia + " km em " + tempo
               + " min (pace " + String.format("%.2f", getPace()) + " min/km)";
    }
}
