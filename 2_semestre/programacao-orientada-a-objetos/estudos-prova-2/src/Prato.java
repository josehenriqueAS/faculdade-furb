public class Prato extends ItemCardapio {
    private char tamanho;

    public Prato(String nome, double precoBase, char tamanho) {
        super(nome, precoBase); setTamanhoInterno(tamanho);
    }

    private void setTamanhoInterno(char tamanho) {
        char t = Character.toUpperCase(tamanho);

        if (t != 'P' && t != 'M' && t != 'G') 
            throw new IllegalArgumentException("Tamanho deve ser P, M ou G.");

        this.tamanho = t;
    }

    public char getTamanho() { 
        return tamanho; 
    }

    @Override 
    public double calcularPreco() {
        switch (tamanho) {
             case 'M': return getPrecoBase() * 1.30; 
             case 'G': return getPrecoBase() * 1.60; 
             default: return getPrecoBase(); 
            }
    }
    @Override 
    public String toString() { 
        return super.toString() + " (tamanho " + tamanho + ")"; 
    }
}
