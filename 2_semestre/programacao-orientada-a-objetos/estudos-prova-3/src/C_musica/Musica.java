package C_musica;

import java.io.Serializable;

public class Musica implements Serializable {
    // ArrayList e String já são Serializable na biblioteca padrão do Java
    private String titulo;
    private double minutos;
    private boolean favorita;

    public Musica(String titulo, double minutos, boolean favorita) {
        this.titulo = titulo;
        this.minutos = minutos;
        this.favorita = favorita;
    }

    public String getTitulo() { return titulo; }
    public double getMinutos() { return minutos; }
    public boolean isFavorita() { return favorita; }

    public String toString() {
        String s = titulo + " - " + minutos + " min";
        if (favorita) {
            s += " (favorita)";
        }
        return s;
    }
}
