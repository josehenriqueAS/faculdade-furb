public class calculadoraV2 {
    private double num1;
    private double num2;
    
    public calculadoraV2(double num1, double num2){
        this.num1 = num1;
        this.num2 = num2;
    }
     public double somar(double num1, double num2) {
        return num1 + num2;
    }
      public double multiplicar(double num1, double num2) {
        return num1 * num2;
    }
    public double subtrair(double num1, double num2){
         return num1 - num2;

    }
    public double dividir(double num1, double num2){
         return num1 / num2;

    }
    public double raiz(double num1){
         return Math.sqrt(num1);

    }
    public double exponenciar(double num1, double num2){
         return Math.exp(num1);

    }
    public static void main(String[] args) {
        calculadoraV2 calc = new calculadoraV2(0, 0);
        double valor = calc.somar(12, 2);
        System.out.println("Soma: " + valor);
        valor = calc.dividir(25, 4);
        System.out.println("Divisao: " + valor);
        valor = calc.multiplicar(10, 5);
        System.out.println("Multiplicação: " + valor);
        valor = calc.subtrair(10, 5);
        System.out.println("subtração: " + valor);
        valor = calc.raiz(9);
        System.out.println("raiz: " + valor);
        valor = calc.exponenciar(3, 3);
        System.out.println("exponenciação: " + valor);
    }

}
