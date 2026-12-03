package biblioteca.negocio;

import java.io.Serializable;
import java.util.ArrayList;

public class Biblioteca implements Serializable {
    private ArrayList<ItemBiblioteca> itens = new ArrayList<>();

    public void cadastarItem(ItemBiblioteca item) throws BibliotecaException{
        for (ItemBiblioteca i : itens) {
            if (i.getTitulo().equalsIgnoreCase(item.getTitulo())) {
                throw new BibliotecaException("Não é possível cadastrar dois títulos com o mesmo nome");
                
            }
        }
        itens.add(item);

      
       
    }
    public String relatorioEmprestimos(){
        String texto= "";
        double total=0;
        for (ItemBiblioteca i : itens) {
            texto += i.getTipo() +" - "+ i.getTitulo() + " - " + " - " + "\n"; total += i.calcularEmprestimo();
        }
        texto += "Total R$ - " + total;
        return texto;

    }
    public double totalRenovacoes(){
        int renovacoes=0;
         for (ItemBiblioteca i : itens) {
            if (i instanceof Renovavel) {
                renovacoes += ((Renovavel)i).calcularRenovacao();
            }
            
         }
         return renovacoes;
    }
}
