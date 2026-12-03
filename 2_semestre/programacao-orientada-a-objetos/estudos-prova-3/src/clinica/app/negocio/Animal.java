package clinica.app.negocio;

import java.io.Serializable;

public abstract class Animal implements Serializable{
    private String nome;
    private double peso;

    public Animal(String nome, double peso) throws RegraNegocioException {

        if (nome == null) {
            throw new RegraNegocioException("Nome inválido");
        }

        if (nome.isEmpty()) {
             throw new RegraNegocioException("Nome obrigatório");
            }

        if (peso<= 0) {
            throw new RegraNegocioException("Peso acima 0 apenas");
        }     
        
        this.nome = nome;
        this.peso = peso;

    }
    public String getNome() {
        return nome;
    }
    public double getPeso() {
        return peso;
    }
    public abstract String getTipo();

     
    public abstract double calcularConsulta();
   
    
    

    
}
