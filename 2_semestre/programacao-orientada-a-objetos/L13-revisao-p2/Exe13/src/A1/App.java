package A1;
public class App {
    public static void main(String[] args) {
        System.out.println("Emitidas: "+Senha.getTotalEmitidas());

        Senha senhaW = new Senha("Caixa");
        System.out.println(senhaW.toString());

        Senha senhaX = new Senha("Gerência");
        System.out.println(senhaX);

        Senha senhaY = new Senha("Caixa");
        try {
            Senha invalida = new Senha(null);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        Senha senhaZ = new Senha("Caixa");
        System.out.println(senhaZ);

        System.out.println("Emitidas: " +Senha.getTotalEmitidas());

    }
}
    