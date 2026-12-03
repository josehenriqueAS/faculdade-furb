import java.util.Scanner;

public class App {

    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma();

        Musica musica1 = new Musica("Bohemian Rhapsody", "Queen", 355);
        Musica musica2 = new Musica("Imagine", "John Lennon", 183);
        Musica musica3 = new Musica("Billie Jean", "Michael Jackson", 294);

        plataforma.cadastrarMusica(musica1);
        plataforma.cadastrarMusica(musica2);
        plataforma.cadastrarMusica(musica3);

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
                        demonstrarPlaylist(musica1, musica2, musica3);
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
                        menuSeguidores(plataforma);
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

    private static void exibirMenu() {
        System.out.println("\n=== SONORA ===");
        System.out.println("1 - Cadastrar música");
        System.out.println("2 - Cadastrar usuário");
        System.out.println("3 - Criar playlist / testar playlist");
        System.out.println("4 - Buscar música por ID");
        System.out.println("5 - Buscar música por título");
        System.out.println("6 - Reproduzir música");
        System.out.println("7 - Listar acervo");
        System.out.println("8 - Gerenciar seguidores");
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

        Musica musica = new Musica(titulo, artista, duracao);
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

    private static void demonstrarPlaylist(Musica m1, Musica m2, Musica m3) {
        Usuario usuario = new Usuario("Teste", "teste@sonora.com");
        Playlist playlist = new Playlist("Favoritas", usuario);

        playlist.adicionar(m1);
        playlist.adicionar(m2);
        playlist.adicionar(m3);

        System.out.println("Playlist: " + playlist.getNome());
        System.out.println("Quantidade: " + playlist.getQuantidade());
        System.out.println("Duração total: " + playlist.getDuracaoTotalSegundos() + " segundos");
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

        System.out.println("Tocando: " + musica.getTitulo());
        System.out.println("Reproduções: " + musica.getReproducoes());
    }

    private static void listarAcervo(Plataforma plataforma) {
        System.out.println("\n=== ACERVO ===");

        for (int id = 1; id <= plataforma.getTotalMusicas(); id++) {
            Musica musica = plataforma.buscarMusicaPorId(id);

            if (musica != null) {
                mostrarMusica(musica);
            }
        }
    }

    private static void menuSeguidores(Plataforma plataforma) {
        if (plataforma.getTotalUsuarios() == 0) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        System.out.println("\n=== GERENCIAR SEGUIDORES ===");
        System.out.println("1 - Seguir usuário");
        System.out.println("2 - Deixar de seguir usuário");
        System.out.println("3 - Listar quem sigo");

        int opcao = lerInteiro("Escolha uma opção: ");

        switch (opcao) {
            case 1:
                seguirUsuario(plataforma);
                break;
            case 2:
                deixarDeSeguir(plataforma);
                break;
            case 3:
                listarSeguindo(plataforma);
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }

    private static Usuario selecionarUsuario(Plataforma plataforma, String mensagem) {
        listarUsuarios(plataforma);
        int id = lerInteiro(mensagem);
        Usuario usuario = plataforma.buscarUsuarioPorId(id);

        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não encontrado.");
        }

        return usuario;
    }

    private static void seguirUsuario(Plataforma plataforma) {
        Usuario usuario = selecionarUsuario(plataforma, "ID do usuário que vai seguir: ");
        Usuario outro = selecionarUsuario(plataforma, "ID do usuário a seguir: ");

        usuario.seguir(outro);
        System.out.println(usuario.getNome() + " agora segue " + outro.getNome() + ".");
    }

    private static void deixarDeSeguir(Plataforma plataforma) {
        Usuario usuario = selecionarUsuario(plataforma, "ID do usuário: ");
        Usuario outro = selecionarUsuario(plataforma, "ID do usuário para deixar de seguir: ");

        usuario.deixarDeSeguir(outro);
        System.out.println(usuario.getNome() + " deixou de seguir " + outro.getNome() + ".");
    }

    private static void listarSeguindo(Plataforma plataforma) {
        Usuario usuario = selecionarUsuario(plataforma, "ID do usuário: ");

        System.out.println("\n" + usuario.getNome() + " segue " + usuario.getQuantidadeSeguindo() + " usuário(s):");

        if (usuario.getQuantidadeSeguindo() == 0) {
            System.out.println("Nenhum usuário seguido.");
            return;
        }

        for (int i = 0; i < usuario.getQuantidadeSeguindo(); i++) {
            Usuario seguido = usuario.getSeguindoNaPosicao(i);
            System.out.println("ID: " + seguido.getId() + " | " + seguido.getNome() + " | " + seguido.getEmail());
        }
    }

    private static void listarUsuarios(Plataforma plataforma) {
        System.out.println("\n=== USUÁRIOS ===");

        for (int i = 0; i < plataforma.getTotalUsuarios(); i++) {
            Usuario usuario = plataforma.getUsuarioNaPosicao(i);
            System.out.println("ID: " + usuario.getId() + " | " + usuario.getNome() + " | " + usuario.getEmail());
        }
    }

    private static void mostrarMusica(Musica musica) {
        System.out.println(
                "ID: " + musica.getId()
                + " | " + musica.getTitulo()
                + " - " + musica.getArtista()
                + " | " + musica.getDuracaoFormatada()
                + " | Reproduções: " + musica.getReproducoes()
        );
    }
}
