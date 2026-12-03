import java.util.Scanner;

public class App {

    private static Scanner scanner = new Scanner(System.in);
    private static Plataforma plataforma = new Plataforma();

    private static Playlist playlistAtual;

    public static void main(String[] args) {

        int opcao = -1;

        while (opcao != 0) {

            mostrarMenu();

            try {

                System.out.print("Escolha uma opção: ");
                String entrada = scanner.nextLine();

                opcao = Integer.parseInt(entrada);

                switch (opcao) {

                    case 1:
                        cadastrarMusica();
                        break;

                    case 2:
                        cadastrarUsuario();
                        break;

                    case 3:
                        criarPlaylist();
                        break;

                    case 4:
                        buscarPorId();
                        break;

                    case 5:
                        buscarPorTitulo();
                        break;

                    case 6:
                        reproduzirMusica();
                        break;

                    case 7:
                        listarAcervo();
                        break;

                    case 0:
                        System.out.println("Programa encerrado.");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Erro: digite um número válido."
                );

            } catch (Exception e) {

                System.out.println(
                        "Erro inesperado: " + e.getMessage()
                );
            }
        }

        scanner.close();
    }

    private static void mostrarMenu() {

        System.out.println();
        System.out.println("========== SONORA ==========");
        System.out.println("1 - Cadastrar música");
        System.out.println("2 - Cadastrar usuário");
        System.out.println("3 - Criar playlist e adicionar músicas");
        System.out.println("4 - Buscar música por ID");
        System.out.println("5 - Buscar música por título");
        System.out.println("6 - Reproduzir uma música");
        System.out.println("7 - Listar acervo");
        System.out.println("0 - Sair");
        System.out.println("============================");
    }

    // =========================================================
    // OPÇÃO 1
    // =========================================================

    private static void cadastrarMusica() {

        try {

            System.out.print("Digite o título: ");
            String titulo = scanner.nextLine();

            System.out.print("Digite o artista: ");
            String artista = scanner.nextLine();

            System.out.print("Digite a duração em segundos: ");
            int duracao = Integer.parseInt(scanner.nextLine());

            Musica musica = new Musica(
                    titulo,
                    artista,
                    duracao
            );

            boolean cadastrou = plataforma.cadastrarMusica(musica);

            if (cadastrou) {

                System.out.println("Música cadastrada!");
                System.out.println("ID: " + musica.getId());

            } else {

                System.out.println(
                        "Não foi possível cadastrar a música."
                );
            }

        } catch (NumberFormatException e) {

            System.out.println(
                    "Erro: a duração precisa ser um número inteiro."
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Não foi possível cadastrar: "
                    + e.getMessage()
            );
        }
    }

    // =========================================================
    // OPÇÃO 2
    // =========================================================

    private static void cadastrarUsuario() {

        try {

            System.out.print("Digite o nome: ");
            String nome = scanner.nextLine();

            System.out.print("Digite o e-mail: ");
            String email = scanner.nextLine();

            Usuario usuario = new Usuario(
                    nome,
                    email
            );

            boolean cadastrou = plataforma.cadastrarUsuario(usuario);

            if (cadastrou) {

                System.out.println("Usuário cadastrado!");
                System.out.println("ID: " + usuario.getId());

            } else {

                System.out.println(
                        "Não foi possível cadastrar o usuário."
                );
            }

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Não foi possível cadastrar: "
                    + e.getMessage()
            );
        }
    }

    // =========================================================
    // OPÇÃO 3
    // =========================================================

    private static void criarPlaylist() {

        try {

            System.out.print("Digite o nome da playlist: ");
            String nome = scanner.nextLine();

            System.out.print("Digite o ID do usuário dono: ");
            int idUsuario = Integer.parseInt(scanner.nextLine());

            Usuario dono = plataforma.buscarUsuarioPorId(idUsuario);

            if (dono == null) {

                System.out.println("Usuário não encontrado.");
                return;
            }

            playlistAtual = new Playlist(nome, dono);

            System.out.println();
            System.out.println("Playlist criada!");
            System.out.println("Nome: " + playlistAtual.getNome());
            System.out.println("Dono: " + dono.getNome());

            while (true) {

                System.out.print(
                        "Digite o ID da música para adicionar "
                        + "(0 para terminar): "
                );

                int idMusica = Integer.parseInt(
                        scanner.nextLine()
                );

                if (idMusica == 0) {
                    break;
                }

                Musica musica =
                        plataforma.buscarMusicaPorId(idMusica);

                if (musica == null) {

                    System.out.println(
                            "Música não encontrada."
                    );

                    continue;
                }

                boolean adicionou =
                        playlistAtual.adicionar(musica);

                if (adicionou) {

                    System.out.println(
                            "Música adicionada à playlist."
                    );

                } else {

                    System.out.println(
                            "Playlist cheia. "
                            + "Não foi possível adicionar."
                    );
                }

                System.out.print(
                        "Deseja adicionar outra música? (s/n): "
                );

                String resposta = scanner.nextLine();

                if (!resposta.equalsIgnoreCase("s")) {
                    break;
                }
            }

            System.out.println();
            System.out.println("Playlist finalizada.");
            System.out.println(
                    "Quantidade: "
                    + playlistAtual.getQuantidade()
            );

            System.out.println(
                    "Duração total: "
                    + formatarDuracao(
                            playlistAtual.getDuracaoTotalSegundos()
                    )
            );

        } catch (NumberFormatException e) {

            System.out.println(
                    "Erro: digite um número válido."
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Erro: " + e.getMessage()
            );
        }
    }

    // =========================================================
    // OPÇÃO 4
    // =========================================================

    private static void buscarPorId() {

        try {

            System.out.print("Digite o ID da música: ");

            int id = Integer.parseInt(
                    scanner.nextLine()
            );

            Musica musica =
                    plataforma.buscarMusicaPorId(id);

            if (musica == null) {

                System.out.println(
                        "Música não encontrada."
                );

            } else {

                mostrarMusica(musica);
            }

        } catch (NumberFormatException e) {

            System.out.println(
                    "Erro: o ID precisa ser um número."
            );
        }
    }

    // =========================================================
    // OPÇÃO 5
    // =========================================================

    private static void buscarPorTitulo() {

        System.out.print("Digite o título: ");
        String titulo = scanner.nextLine();

        Musica musica =
                plataforma.buscarMusica(titulo);

        if (musica == null) {

            System.out.println(
                    "Música não encontrada."
            );

        } else {

            mostrarMusica(musica);
        }
    }

    // =========================================================
    // OPÇÃO 6 - REPRODUZIR MÚSICA
    // =========================================================

    private static void reproduzirMusica() {

        try {

            System.out.print(
                    "Digite o ID da música: "
            );

            String entrada = scanner.nextLine();

            int id = Integer.parseInt(entrada);

            Musica musica =
                    plataforma.buscarMusicaPorId(id);

            if (musica == null) {

                System.out.println(
                        "Música não encontrada."
                );

                return;
            }

            musica.reproduzir();

            System.out.println();
            System.out.println(
                    "Música reproduzida com sucesso!"
            );

            System.out.println(
                    "ID: " + musica.getId()
            );

            System.out.println(
                    "Título: " + musica.getTitulo()
            );

            System.out.println(
                    "Artista: " + musica.getArtista()
            );

            System.out.println(
                    "Duração: "
                    + musica.getDuracaoFormatada()
            );

            System.out.println(
                    "Reproduções: "
                    + musica.getReproducoes()
            );

        } catch (NumberFormatException e) {

            System.out.println(
                    "Erro: digite um ID numérico."
            );

        } finally {

            System.out.println(
                    "Operação de reprodução finalizada."
            );
        }
    }

    // =========================================================
    // OPÇÃO 7
    // =========================================================

    private static void listarAcervo() {

        System.out.println();
        System.out.println("========== ACERVO ==========");

        int total = plataforma.getTotalMusicas();

        if (total == 0) {

            System.out.println(
                    "Nenhuma música cadastrada."
            );

            return;
        }

        for (int i = 1; i <= total; i++) {

            Musica musica =
                    plataforma.buscarMusicaPorId(i);

            if (musica != null) {

                mostrarMusica(musica);

                System.out.println(
                        "----------------------------"
                );
            }
        }

        System.out.println(
                "Total de músicas: " + total
        );

        System.out.println("============================");
    }

    // =========================================================
    // MÉTODO AUXILIAR
    // =========================================================

    private static void mostrarMusica(Musica musica) {

        System.out.println();
        System.out.println("ID: " + musica.getId());
        System.out.println("Título: " + musica.getTitulo());
        System.out.println("Artista: " + musica.getArtista());
        System.out.println(
                "Duração: " + musica.getDuracaoFormatada()
        );
        System.out.println(
                "Reproduções: " + musica.getReproducoes()
        );
    }

    // =========================================================
    // FORMATA DURAÇÃO
    // =========================================================

    private static String formatarDuracao(int segundos) {

        int minutos = segundos / 60;
        int segundosRestantes = segundos % 60;

        return String.format(
                "%02d:%02d",
                minutos,
                segundosRestantes
        );
    }
}