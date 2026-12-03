package B_trem;

import java.util.ArrayList;

public class TesteTrem {
    public static void main(String[] args) throws Exception {
        ArrayList<Trem> lista = new ArrayList<>();
        lista.add(new Trem("Azul", 200, 150));
        lista.add(new Trem("Verde", 100, 100));

        Arquivos.exportarTexto(lista, "trens.txt");
        ArrayList<Trem> lidos = Arquivos.importarTexto("trens.txt");

        System.out.println("Trens lidos: " + lidos.size());
        for (Trem t : lidos) {
            System.out.println(t);
        }
        Arquivos.registrarLog("trens.log", "Teste concluído");
    }
}
