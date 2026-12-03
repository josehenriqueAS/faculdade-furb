package clinica.app.negocio;

public class Cachorro extends Animal implements Vacinavel{

    


    public Cachorro(String nome, double peso) throws RegraNegocioException {
        super(nome, peso);
    }
     @Override 
    public double calcularConsulta() {
      return 50 + (getPeso() * 2);
    }

    @Override
    public String getTipo() {
          return "Cachorro";
        
    }
    @Override 
    public double calcularCustoVacina() {
        return 40;
    }

}
