package biblioteca.negocio;

import java.io.Serializable;

public abstract class ItemBiblioteca implements Serializable {

private String titulo;
private int paginas;

public ItemBiblioteca(String titulo, int paginas) {
    this.titulo = titulo;
    this.paginas = paginas;
}

public String getTitulo() {
    return titulo;
}

public abstract String getTipo();

public abstract double calcularEmprestimo();
}




    

