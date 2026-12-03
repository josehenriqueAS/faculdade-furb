package C;

import java.util.ArrayList;

public class Orcamento {
    private Cliente solicitante;
    private Entrega entrega;
    private ArrayList<ItemSetUp> itens = new ArrayList<>();

    public Orcamento(Cliente solicitante, String cidade, int prazoDias) {
        setSolicitante(solicitante);
        this.entrega = new Entrega(cidade, prazoDias);

    }

    public void setSolicitante(Cliente solicitante) {
        if (solicitante == null) {
            throw new IllegalArgumentException("Solicitante obrigatório");
        }
        this.solicitante = solicitante;
    }

    public Cliente getSolicitante() {
        return solicitante;
    }

    public String getCidadeEntrega() {
        return entrega.getCidade();
    }

    public int getPrazoEntrega() {
        return entrega.getPrazoDias();
    }

    public ArrayList<ItemSetUp> getItens() {
        return itens;
    }
    public void adicionarItem(ItemSetUp item){
 //item invalido?
        if (item == null) {
            throw new IllegalArgumentException("Item inválido");
        } // item ja esta na lista?
        if (itens.contains(item)) {
            throw new IllegalStateException("Item já incluído no orçamento");
        }//no enunciado pede que seja até 5 itens
        if (itens.size()>=5) {
            throw new IllegalStateException("Orçamento lotado");
        }
      itens.add(item);
    }
    public void removerItem(ItemSetUp item){
        if (item == null) {
            throw new IllegalArgumentException("Item não encontrado no orçamento");
        } // item nao esta na lista
        if (!itens.contains(item)) {
            throw new IllegalStateException("Item não encontrado no orçamento");
        }
        
      itens.remove(item);
    }
    public double calcularValorTotal(){
     double total = 0;
     for (ItemSetUp item : itens) {
        total += item.calcularPreco();
     }
     return total;
    }
    public double calcularTotalGarantia(){
        double total = 0;
     for (ItemSetUp item : itens) {
        if (item instanceof ComGarantia) {
            total += ((ComGarantia) item).calcularGarantiaEstendida();
        }
     }
     return total;
      
    }

}
