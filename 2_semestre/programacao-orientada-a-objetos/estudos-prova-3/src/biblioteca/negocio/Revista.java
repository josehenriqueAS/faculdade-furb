package biblioteca.negocio;

public class Revista extends ItemBiblioteca {

    public Revista(String titulo, int paginas) {
        super(titulo,paginas);
    }

    @Override
    public String getTipo() {
       return "Revista";
    }

    @Override
    public double calcularEmprestimo() {
        return 2;
    }
    
}
