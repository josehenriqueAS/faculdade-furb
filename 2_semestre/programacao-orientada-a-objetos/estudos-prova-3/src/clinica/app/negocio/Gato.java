package clinica.app.negocio;
public class Gato extends Animal {


    public Gato(String nome, double peso) throws RegraNegocioException {
        super(nome, peso);
        
    }
    @Override
    public String getTipo() {
        
        return "Gato";
    }
     
    @Override
    public double calcularConsulta() {
        return 60;
       
    }

    
}
