import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class Ex1{

    public static void main(String[] args) throws IOException {
        // A etiqueta: só representa o caminho, não cria nada
        File arquivo = new File("teste.txt");

        // 1) Pergunta para a etiqueta se o arquivo existe
        System.out.println("Existe? "+ arquivo.exists());

        // 2) Abre o cano de gravação. Quem grava cria o arquivo!
        FileOutputStream fos = new FileOutputStream(arquivo);
        fos.write(10); // 1 byte
        fos.write(20); // 1 byte
        fos.write(30); // 1 byte
        fos.close(); // fechao arquivo

        // 3) Pergunta de novo para a etiqueta
        System.out.println("Existe? " + arquivo.exists());
        System.out.println("É arquivo? " + arquivo.isFile());
        System.out.println("Tamanho: " + arquivo.length() + " bytes");





    }
}