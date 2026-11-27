import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final Biblioteca biblioteca = new Biblioteca();

    public static void main(String[] args) {
        biblioteca.seed();
        boolean rodando = true;

        while (rodando) {
            exibirMenu();
            int opcao = lerInt("Opção: ");
            switch (opcao) {
                case 1 -> listarDisponiveis();
                case 2 -> emprestar();
                case 3 -> cadastrarLivro();
                case 4 -> cadastrarCliente();
                case 5 -> cadastrarAutor();
                case 6 -> buscar();
                case 7 -> listarClientes();
                case 8 -> historicoCliente();
                case 9 -> devolver();
                case 0 -> rodando = false;
                default -> System.out.println("Opção inválida.\n");
            }
        }
        System.out.println("\nObrigado por usar a Biblioteca. Até logo!");
    }

    private static void exibirMenu() {
        System.out.println("\n===== BIBLIOTECA =====");
        System.out.println("1 - Ver livros disponíveis");
        System.out.println("2 - Emprestar livro");
        System.out.println("3 - Cadastrar novo livro");
        System.out.println("4 - Cadastrar cliente");
        System.out.println("5 - Cadastrar autor");
        System.out.println("6 - Buscar livro (por título/autor)");
        System.out.println("7 - Listar clientes");
        System.out.println("8 - Histórico de um cliente");
        System.out.println("9 - Devolver livro");
        System.out.println("0 - Sair");
    }

    // ---------- Ações ----------
    private static void listarDisponiveis() {
        List<Livro> disp = biblioteca.listarDisponiveis();
        if (disp.isEmpty()) {
            System.out.println("Nenhum livro disponível no momento.");
            return;
        }
        System.out.println("\n--- Livros disponíveis ---");
        disp.forEach(System.out::println);
    }

    private static void emprestar() {
        List<Livro> disp = biblioteca.listarDisponiveis();
        if (disp.isEmpty()) {
            System.out.println("Não há livros disponíveis para empréstimo.");
            return;
        }
        disp.forEach(System.out::println);

        int id = lerInt("Id do livro que deseja emprestar: ");
        String nome = lerString("Seu nome: ");
        String email = lerString("Seu email: ");

        Cliente cliente = biblioteca.buscarOuCriarCliente(nome, email);
        try {
            Emprestimo e = biblioteca.realizarEmprestimo(id, cliente);
            System.out.println("\n✔ Empréstimo realizado com sucesso!");
            System.out.println(e);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            System.out.println("✘ Erro: " + ex.getMessage());
        }
    }

    private static void devolver() {
        int id = lerInt("Id do empréstimo a devolver: ");
        try {
            Emprestimo e = biblioteca.devolver(id);
            System.out.println("✔ Livro devolvido: " + e.getLivro().getTitulo());
        } catch (Exception ex) {
            System.out.println("✘ Erro: " + ex.getMessage());
        }
    }

    private static void cadastrarLivro() {
        String titulo = lerString("Título do livro: ");
        if (biblioteca.listarAutores().isEmpty()) {
            System.out.println("Nenhum autor cadastrado. Cadastre um autor primeiro.");
            return;
        }
        System.out.println("\nAutores disponíveis:");
        biblioteca.listarAutores().forEach(System.out::println);
        int idAutor = lerInt("Id do autor: ");
        Autor autor = biblioteca.listarAutores().stream()
                .filter(a -> a.getId() == idAutor)
                .findFirst()
                .orElse(null);
        if (autor == null) {
            System.out.println("Autor não encontrado.");
            return;
        }
        Livro l = biblioteca.cadastrarLivro(titulo, autor);
        System.out.println("✔ Livro cadastrado: " + l);
    }

    private static void cadastrarCliente() {
        String nome = lerString("Nome do cliente: ");
        String email = lerString("Email: ");
        Cliente c = biblioteca.cadastrarCliente(nome, email);
        System.out.println("✔ Cliente cadastrado: " + c);
    }

    private static void cadastrarAutor() {
        String nome = lerString("Nome do autor: ");
        LocalDate nascimento = lerData("Data de nascimento");
        Autor a = biblioteca.cadastrarAutor(nome, nascimento);
        System.out.println("✔ Autor cadastrado: " + a);
    }

    private static void buscar() {
        System.out.println("1 - Por título\n2 - Por autor");
        int op = lerInt("Escolha: ");
        String trecho = lerString("Trecho a buscar: ");
        List<Livro> resultado = op == 2
                ? biblioteca.buscarPorAutor(trecho)
                : biblioteca.buscarPorTitulo(trecho);
        if (resultado.isEmpty()) {
            System.out.println("Nenhum livro encontrado.");
        } else {
            resultado.forEach(System.out::println);
        }
    }

    private static void listarClientes() {
        if (biblioteca.listarClientes().isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        biblioteca.listarClientes().forEach(System.out::println);
    }

    private static void historicoCliente() {
        listarClientes();
        int id = lerInt("Id do cliente: ");
        Cliente c = biblioteca.listarClientes().stream()
                .filter(x -> x.getId() == id)
                .findFirst()
                .orElse(null);
        if (c == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        List<Emprestimo> hist = biblioteca.historicoCliente(c);
        if (hist.isEmpty()) {
            System.out.println(c.getNome() + " ainda não fez empréstimos.");
        } else {
            System.out.println("\n--- Histórico de " + c.getNome() + " ---");
            hist.forEach(System.out::println);
        }
    }

    // ---------- Helpers de entrada ----------
    private static int lerInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    private static String lerString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    private static LocalDate lerData(String msg) {
        while (true) {
            try {
                System.out.print(msg + " (aaaa-mm-dd): ");
                return LocalDate.parse(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Data inválida. Use o formato aaaa-mm-dd.");
            }
        }
    }
}