package A_corrida;

import java.util.ArrayList;

public class TesteCorrida {
    public static void main(String[] args) throws Exception {
        ArrayList<Corrida> lista = new ArrayList<>();
        lista.add(new Corrida("Treino leve", 5, 30));
        lista.add(new Corrida("Longão", 10, 52));

        Arquivos.salvar(lista, "corridas.dat");
        ArrayList<Corrida> lidas = Arquivos.carregar("corridas.dat");

        System.out.println("Corridas lidas: " + lidas.size());
        for (Corrida c : lidas) {
            System.out.println(c);
        }
        Arquivos.registrarLog("corridas.log", "Teste concluído");
    }
}
