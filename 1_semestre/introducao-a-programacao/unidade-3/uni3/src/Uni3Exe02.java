import java.util.Scanner;

public class Uni3Exe02 {
    private float valorDocalcado;
    private float percentualDesconto; 
    //construtor
    
    public Uni3Exe02 (float valor, float Desconto){
        this.valorDocalcado = valor;
        this.percentualDesconto = Desconto;

    }
    public float valorEmDinheirosDoDesconto(){
        return this.valorDocalcado * (this.percentualDesconto / 100);
    }
        public float valorTotalAPaga (){
            return this.valorDocalcado - valorEmDinheirosDoDesconto();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o valor do tênis");
        float valorTenis = sc.nextFloat();
        float percentual = 12.0f;
        Uni3Exe02 calcado = new Uni3Exe02 (valorTenis, percentual);
        System.out.println("valor de desconto R$: " + calcado.valorEmDinheirosDoDesconto());
        System.out.println("O preço do par de sapatos com desconto é R$: " + calcado.valorTotalAPaga()); 
       sc.close();
    }
    



}
    

