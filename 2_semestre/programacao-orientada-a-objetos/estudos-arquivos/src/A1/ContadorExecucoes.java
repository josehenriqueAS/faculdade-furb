package A1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ContadorExecucoes {
    public static void main(String[] args) throws IOException {

        File arquivo = new File("acessos.dat");
        int contador = 0;

        /*
         * // Precisa testar exists() porque na 1ª execução o arquivo ainda não existe
         * // (exists() retorna false). Sem o teste, o new FileInputStream tentaria ler
         * // um arquivo inexistente e lançaria FileNotFoundException logo na 1ª
         * execução.
         * 
         */

        if (arquivo.exists()) {
            try (DataInputStream dis = new DataInputStream(new FileInputStream(arquivo))) {
                contador = dis.readInt();

            }

        }
        contador++;
        /*
         * // Grava SEM true, porque o arquivo deve guardar só o número atual.
         * // Com true, cada execução acrescentaria mais 4 bytes no final (o arquivo
         * // cresceria sem parar) e o readInt leria sempre o primeiro int gravado (1),
         * // então o contador ficaria travado em 2.
         */
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(arquivo))) {
            dos.writeInt(contador);
        }

        /*
         * // Depois de 10 execuções o arquivo tem 4 bytes: como grava sem true,
         * // cada execução recria o arquivo com um único int, e um int ocupa
         * // sempre 4 bytes, não importa o valor (1 ou 10).
         */
        System.out.println("Execução número " + contador);

    }
}