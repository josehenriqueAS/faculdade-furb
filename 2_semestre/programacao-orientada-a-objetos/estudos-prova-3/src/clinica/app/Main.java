package clinica.app;

import clinica.app.negocio.*;

public class Main {
    public static void main(String[] args) {
        Clinica clinica;

        try {
            clinica = Persistencia.carregar("clinica.dat");
        } catch (Exception e) {
            clinica = new Clinica();
        }

        try {
            Cachorro cachorro = new Cachorro("Pingo", 7);
            Gato gato = new Gato("Piroca", 4);
            clinica.cadastrarAnimal(cachorro);
            clinica.cadastrarAnimal(gato);
            System.out.println(clinica.relatorioConsultas() + "\n" + "Total de vacinas: R$ " + 
            clinica.totalVacinas());
        } catch (RegraNegocioException e) {
            System.out.println(e.getMessage());
        }

        // nome repetidoo teste
        try {
            Cachorro cachorro = new Cachorro("pingo", 7);
            clinica.cadastrarAnimal(cachorro);

           

        } catch (RegraNegocioException e) {
            System.out.println(e.getMessage());
        }

        try {
            Persistencia.salvar(clinica, "clinica.dat");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

}