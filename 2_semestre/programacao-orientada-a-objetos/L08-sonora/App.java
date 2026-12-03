import java.util.Scanner;

public class App {

    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma();

        Musica musica1 = new Musica("Bohemian Rhapsody", 355, "Queen", "A Night at the Opera");
        Musica musica2 = new Musica("Imagine", 183, "John Lennon", "Imagine");
        Podcast podcast = new Podcast("Tecnologia em foco", 1800, "Ana Silva", 1);

        plataforma.cadastrarMusica(musica1);
        plataforma.cadastrarMusica(musica2);

        demonstrarHeranca(musica1, musica2, podcast);

        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1:
                        cadastrarMusica(plataforma);
                        break;
                    case 2:
                        cadastrarUsuario(plataforma);
                        break;
                    case 3:
                        demonstrarPlaylist(musica1, musica2);
                        break;
                    case 4:
                        buscarPorId(plataforma);
                        break;
                    case 5:
                        buscarPorTitulo(plataforma);
                        break;
                    case 6:
                        reproduzirMusica(plataforma);
                        break;
                    case 7:
                        listarAcervo(plataforma);
                        break;
                    case 8:
                        demonstrarSeguir();
                        break;
                    case 0:
                        System.out.println("Programa encerrado.");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
                System.out.println("Erro: " + e.getMessage());
            } finally {
                if (opcao != 0) {
                    System.out.println("------------------------------");
                }
            }
        } while (opcao != 0);

        teclado.close();
    }

    private static void demonstrarHeranca(Musica musica1, Musica musica2, Podcast podcast) {
        System.out.println("=== DEMONSTRAÇÃO DA HERANÇA ===");
        musica1.reproduzir();
        musica2.reproduzir();
        podcast.reproduzir();

        System.out.println(musica1);
        System.out.println(musica2);
        System.out.println(podcast);
        System.out.println();
    }

    private static void exibirMenu() {
        System.out.println("\n=== SONORA ===");
        System.out.println("1 - Cadastrar música");
        System.out.println("2 - Cadastrar usuário");
        System.out.println("3 - Criar playlist / testar playlist");
        System.out.println("4 - Buscar música por ID");
        System.out.println("5 - Buscar música por título");
        System.out.println("6 - Reproduzir música");
        System.out.println("7 - Listar acervo");
        System.out.println("8 - Testar seguir usuário");
        System.out.println("0 - Sair");
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(teclado.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    private static void cadastrarMusica(Plataforma plataforma) {
        System.out.print("Título: ");
        String titulo = teclado.nextLine();

        System.out.print("Artista: ");
        String artista = teclado.nextLine();

        int duracao = lerInteiro("Duração em segundos: ");

        System.out.print("Álbum: ");
        String album = teclado.nextLine();

        Musica musica = new Musica(titulo, duracao, artista, album);
        plataforma.cadastrarMusica(musica);

        System.out.println("Música cadastrada! ID: " + musica.getId());
    }

    private static void cadastrarUsuario(Plataforma plataforma) {
        System.out.print("Nome: ");
        String nome = teclado.nextLine();

        System.out.print("E-mail: ");
        String email = teclado.nextLine();

        Usuario usuario = new Usuario(nome, email);
        plataforma.cadastrarUsuario(usuario);

        System.out.println("Usuário cadastrado! ID: " + usuario.getId());
    }

    private static void demonstrarPlaylist(Musica m1, Musica m2) {
        Usuario usuario = new Usuario("Teste", "teste@sonora.com");
        Playlist playlist = new Playlist("Favoritas", usuario);

        playlist.adicionar(m1);
        playlist.adicionar(m2);

        System.out.println("Playlist: " + playlist.getNome());
        System.out.println("Quantidade: " + playlist.getQuantidade());
        System.out.println("Duração total: " + playlist.getDuracaoTotalSegundos() + " segundos");
        playlist.reproduzirTudo();
    }

    private static void buscarPorId(Plataforma plataforma) {
        int id = lerInteiro("Digite o ID da música: ");
        Musica musica = plataforma.buscarMusicaPorId(id);

        if (musica == null) {
            System.out.println("Música não encontrada.");
        } else {
            mostrarMusica(musica);
        }
    }

    private static void buscarPorTitulo(Plataforma plataforma) {
        System.out.print("Digite o título: ");
        String titulo = teclado.nextLine();

        Musica musica = plataforma.buscarMusica(titulo);

        if (musica == null) {
            System.out.println("Música não encontrada.");
        } else {
            mostrarMusica(musica);
        }
    }

    private static void reproduzirMusica(Plataforma plataforma) {
        int id = lerInteiro("Digite o ID da música: ");
        Musica musica = plataforma.buscarMusicaPorId(id);

        if (musica == null) {
            System.out.println("Música não encontrada.");
            return;
        }

        musica.reproduzir();
    }

    private static void listarAcervo(Plataforma plataforma) {
        System.out.println("\n=== ACERVO ===");

        for (int id = 1; id <= plataforma.getTotalMusicas() + 10; id++) {
            Musica musica = plataforma.buscarMusicaPorId(id);
            if (musica != null) {
                mostrarMusica(musica);
            }
        }
    }

    private static void demonstrarSeguir() {
        Usuario usuario1 = new Usuario("Alice", "alice@sonora.com");
        Usuario usuario2 = new Usuario("Bruno", "bruno@sonora.com");

        usuario1.seguir(usuario2);

        System.out.println(usuario1.getNome() + " segue "
                + usuario1.getQuantidadeSeguindo() + " usuário(s).");

        usuario1.deixarDeSeguir(usuario2);

        System.out.println("Depois de deixar de seguir: "
                + usuario1.getQuantidadeSeguindo() + " usuário(s).");
    }

    private static void mostrarMusica(Musica musica) {
        System.out.println(musica + " | " + musica.getDuracaoFormatada());
    }
}
