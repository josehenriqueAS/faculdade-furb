package A2;

import java.io.IOException;
import java.io.RandomAccessFile;

public class Boletim {
    public static void alterarNota(RandomAccessFile raf, int indice, double novaNota) throws IOException {
        int total = (int) (raf.length() / 12);

        if (0 > indice || indice >= total) {
            throw new IllegalArgumentException("Índice inválido");
        }
        // seek(indice * 12 + 4):
        // - indice: quantos alunos ficam ANTES do aluno que eu quero (conta do 0)
        // - 12: tamanho de cada registro em bytes (int 4 + double 8)
        // - indice * 12: o byte onde o aluno começa
        // - + 4: pula a matrícula (int, 4 bytes) e chega onde a nota (double) começa
        raf.seek(indice * 12 + 4);

        raf.seek(indice * 12 + 4);
        raf.writeDouble(novaNota);

    }

    public static void main(String[] args) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile("notas.dat", "rw")) {
            raf.setLength(0);

            raf.writeInt(101); // aluno 0: matrícula
            raf.writeDouble(7.0); // aluno 0: nota

            raf.writeInt(102); // aluno 1
            raf.writeDouble(5.5);

            raf.writeInt(103); // aluno 2
            raf.writeDouble(8.0);

            raf.writeInt(104); // aluno 3
            raf.writeDouble(6.0);

            alterarNota(raf, 1, 7.5);

            try {
                alterarNota(raf, 4, 9.0);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
            raf.seek(0);
            for (int i = 0; i < 4; i++) {
                int matricula = raf.readInt();
                double nota = raf.readDouble();
                System.err.println(matricula + " - " + nota);
            }
            System.out.println("Tamanho: " + raf.length() + " bytes");
        }

    }

}
