public class calculadora {
    private int num1;
    private int num2;
    private int resultado;

    public calculadora(int num1, int num2){ // construtor da classe
        this.num1 = num1;
        this.num2 = num2;
 
    }

    public int somar() {
        return this.num1 + this.num2;
    }

    public int somaDoisNumeros(int n1, int n2) {
        return n1 + n2;
    }

    public void obterNumeros() {
        // faz alguma coisa
    }

    public static void main(String[] args) {
        calculadora calc = new calculadora(1, 2);
        int valor = calc.somaDoisNumeros(10, 5);
        System.out.println(valor);
        valor = calc.somaDoisNumeros(7, 88);
        System.out.println(valor);

        valor = calc.somar();
        System.out.println(valor);
    }
}
