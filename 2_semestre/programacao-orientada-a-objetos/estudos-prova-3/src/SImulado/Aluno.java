package SImulado;

import java.io.Serializable;
import java.util.ArrayList;

public class Aluno implements Serializable {
    private String nome;
    private int codigoMatricula;
    private String turma;
    private ArrayList<Nota> notas = new ArrayList<>();

    public Aluno(String nome, int codigoMatricula, String turma) {
        this.nome = nome;
        this.codigoMatricula = codigoMatricula;
        this.turma = turma;
    }

    public void adicionarNota(Nota nota) {
        notas.add(nota);
    }

    public ArrayList<Nota> getNotas() {

        return notas;

    }

    public double getMedia() {
        if (notas.isEmpty()) {
            return 0;
        }
        double soma = 0;
        for (Nota n : notas) {
            soma += n.getNota();
        }
        return soma / notas.size();
    }

}
