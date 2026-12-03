
import java.util.Scanner;

public class App {

    static Scanner scanner = new Scanner(System.in);
    static Plataforma plataforma = new Plataforma();
    static Playlist playlistAtual;

    public static void main(String[] args) {

        int opcao = -1;

        while (opcao != 0) {

            mostrarMenu();

            System.out.print("Escolha uma opção: ");
            opcao = Integer.parseInt(scanner.nextLine());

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

    private static void cadastrarMusica() {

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

        if (plataforma.cadastrarMusica(musica)) {

            System.out.println("Música cadastrada!");
            System.out.println("ID: " + musica.getId());

        } else {

            System.out.println(
                    "Não foi possível cadastrar a música."
            );
        }
    }

    private static void cadastrarUsuario() {

        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o e-mail: ");
        String email = scanner.nextLine();

        Usuario usuario = new Usuario(nome, email);

        if (plataforma.cadastrarUsuario(usuario)) {

            System.out.println("Usuário cadastrado!");
            System.out.println("ID: " + usuario.getId());

        } else {

            System.out.println(
                    "Não foi possível cadastrar o usuário."
            );
        }
    }

    private static void criarPlaylist() {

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

        String resposta = "s";

        while (resposta.equalsIgnoreCase("s")) {

            System.out.print(
                    "Digite o ID da música para adicionar: "
            );

            int idMusica = Integer.parseInt(scanner.nextLine());

            Musica musica =
                    plataforma.buscarMusicaPorId(idMusica);

            if (musica == null) {

                System.out.println(
                        "Música não encontrada."
                );

            } else {

                if (playlistAtual.adicionar(musica)) {

                    System.out.println(
                            "Música adicionada à playlist."
                    );

                } else {

                    System.out.println(
                            "Não foi possível adicionar a música."
                    );
                }
            }

            System.out.print(
                    "Deseja adicionar outra música? (s/n): "
            );

            resposta = scanner.nextLine();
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
    }

    private static void buscarPorId() {

        System.out.print("Digite o ID da música: ");
        int id = Integer.parseInt(scanner.nextLine());

        Musica musica =
                plataforma.buscarMusicaPorId(id);

        if (musica == null) {

            System.out.println(
                    "Música não encontrada."
            );

        } else {

            mostrarMusica(musica);
        }
    }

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

    private static void reproduzirMusica() {

        System.out.print("Digite o ID da música: ");
        int id = Integer.parseInt(scanner.nextLine());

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

        mostrarMusica(musica);
    }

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

        for (int i = 0; i < total; i++) {

            Musica musica =
                    plataforma.buscarMusicaPorId(i + 1);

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

    private static void mostrarMusica(Musica musica) {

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

