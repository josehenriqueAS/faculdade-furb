package biblioteca.negocio;

public class Livro extends ItemBiblioteca implements  Renovavel{
    private int paginas;
    public Livro(String titulo, int paginas) {
        super(titulo, paginas);
        
    }

    @Override
    public double calcularEmprestimo() {
        
        return 3 + (0.02* paginas);

        
    }

    @Override
    public String getTipo() {
        
        return "Livro";
    }

    @Override
    public double calcularRenovacao() {
       return  1.50;
    }

    

    
    
}
