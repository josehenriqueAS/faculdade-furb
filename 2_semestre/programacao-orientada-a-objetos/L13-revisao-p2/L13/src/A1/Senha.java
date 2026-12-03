package A1;
public class Senha {
    private int numero;
    private String setor;
    private static int totalEmitidas;

    // O que precisa ser static para o código funcionar, e por quê? R= total
    // emitidas, porque se não for static, cada vez que eu instanciar um objeto, ele
    // reiniciara a variavel e todas as senhas sempre vao de 0 pra 1, se for static
    // aqui nessa classe, os obejtos criados acessam a variavel mas nao o modificam,
    // somando o numero total sempe a cada obejto senha criado.

    /*
     * Por que getTotalEmitidas() também precisa ser static? O que acontece com a
     * chamada Senha.getTotalEmitidas() se ele não for?
     * R= se não tuver o static no metodo tambem, ele vira metodo do objeto, se eu
     * chamar pela classe, dá erro de compilação, ja que teria que chamar pelo
     * objeto. Quando eu uso o static, ele vira metodo da classe, dai eu posso
     * chamar pelo diretamente pela classe.
     */

    //  Em que linha do construtor o contador é incrementado, e por que essa posição garante o item c)? R= O contador é incrementado na linha 11, depois da validação do setor.
    // Se o setor for inválido, o throw interrompe o construtor antes do
    // totalEmitidas++, então a senha inválida não consome número. Assim, a
    // próxima senha válida recebe o número seguinte correto (4, e não 5).

    public Senha(String setor) {
        if (setor == null || setor.isEmpty()) {
            throw new IllegalArgumentException("Setor obrigatório");
        }
        this.setor = setor;
        totalEmitidas++;
        numero = totalEmitidas;
    }

    public int getNumero() {
        return numero;
    }

    public String getSetor() {
        return setor;
    }

    public static int getTotalEmitidas() {
        return totalEmitidas;
    }

    public String toString() {

        return setor.toString();

    }

}
