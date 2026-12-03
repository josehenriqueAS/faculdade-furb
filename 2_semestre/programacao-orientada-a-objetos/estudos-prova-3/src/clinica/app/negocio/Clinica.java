package clinica.app.negocio;
import java.io.Serializable;
import java.util.ArrayList;

public class Clinica implements Serializable {
    private ArrayList<Animal> animais= new ArrayList<>();

    public void cadastrarAnimal  (Animal animal)throws RegraNegocioException {
        for (Animal a : animais) {
            if (a.getNome().equalsIgnoreCase(animal.getNome()) ) {
                throw new RegraNegocioException("Animal já cadastrado");
            }
        }
        animais.add(animal);


    }

    public String relatorioConsultas() {
        String texto="";
        double total = 0;

        for (Animal a : animais) {
            texto += a.getTipo()+ " - "  + a.getNome() + " - " + a.calcularConsulta()+ "\n";
            total += a.calcularConsulta();
        }
        texto += "Total - R$ " + total;
        return texto;
    
    }

    public double totalVacinas() {
        double total=0;
        for (Animal a : animais) {
            if (a instanceof Vacinavel){
                total += ((Vacinavel)a).calcularCustoVacina();
            }
        }
        return total;
    }

}
