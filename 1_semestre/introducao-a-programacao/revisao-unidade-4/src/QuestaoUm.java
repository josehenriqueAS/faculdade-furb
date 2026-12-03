import java.util.Scanner;

public class QuestaoUm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int senha;
        String usuario;

        System.out.println("Digite o usuário");
        usuario = sc.next();
        System.out.println("Digite a senha");
        senha = sc.nextInt();

       

        if (!usuario.equals("admin")) {
           
                System.out.println("Usuário Inválido");
                
            }else{
                if (senha != 1234) {
                    System.out.println("Senha inválida");
                }else{
                    System.out.println("Login bem sucedido");
                }sc.close();
            }

    
}
}
