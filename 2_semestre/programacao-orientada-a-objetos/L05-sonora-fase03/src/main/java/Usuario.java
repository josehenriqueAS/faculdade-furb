public class Usuario {

    private static int proximoId = 1;

    private int id;
    private String nome;
    private String email;

    public Usuario(String nome, String email) {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nome inválido: o nome não pode ser vazio."
            );
        }

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "E-mail inválido: o e-mail não pode ser vazio."
            );
        }

        if (!email.contains("@")) {
            throw new IllegalArgumentException(
                    "E-mail inválido: o e-mail deve conter @."
            );
        }

        this.id = proximoId++;
        this.nome = nome;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}