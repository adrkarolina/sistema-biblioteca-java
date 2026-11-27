import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Biblioteca {
    private final List<Livro> livros = new ArrayList<>();
    private final List<Autor> autores = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();
    private final List<Cliente> clientes = new ArrayList<>();

    private int proximoIdLivro = 1;
    private int proximoIdAutor = 1;
    private int proximoIdCliente = 1;
    private int proximoIdEmprestimo = 1;

    // ---------- Cadastros ----------
    public Autor cadastrarAutor(String nome, LocalDate dataNascimento) {
        Autor a = new Autor(proximoIdAutor++, nome, dataNascimento);
        autores.add(a);
        return a;
    }

    public Livro cadastrarLivro(String titulo, Autor autor) {
        Livro l = new Livro(proximoIdLivro++, titulo, autor);
        livros.add(l);
        return l;
    }

    public Cliente cadastrarCliente(String nome, String email) {
        Cliente c = new Cliente(proximoIdCliente++, nome, email);
        clientes.add(c);
        return c;
    }

    public Cliente buscarOuCriarCliente(String nome, String email) {
        return clientes.stream()
                .filter(c -> c.getNome().equalsIgnoreCase(nome)
                        && c.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElseGet(() -> cadastrarCliente(nome, email));
    }

    // ---------- Consultas ----------
    public List<Livro> listarDisponiveis() {
        return livros.stream().filter(Livro::isDisponivel).collect(Collectors.toList());
    }

    public List<Livro> listarTodos() { return livros; }
    public List<Autor> listarAutores() { return autores; }
    public List<Cliente> listarClientes() { return clientes; }
    public List<Emprestimo> listarEmprestimos() { return emprestimos; }

    public Optional<Livro> buscarLivroPorId(int id) {
        return livros.stream().filter(l -> l.getId() == id).findFirst();
    }

    public List<Livro> buscarPorTitulo(String trecho) {
        String t = trecho.toLowerCase();
        return livros.stream()
                .filter(l -> l.getTitulo().toLowerCase().contains(t))
                .collect(Collectors.toList());
    }

    public List<Livro> buscarPorAutor(String trecho) {
        String t = trecho.toLowerCase();
        return livros.stream()
                .filter(l -> l.getAutor().getNome().toLowerCase().contains(t))
                .collect(Collectors.toList());
    }

    public List<Emprestimo> historicoCliente(Cliente c) {
        return emprestimos.stream()
                .filter(e -> e.getCliente().getId() == c.getId())
                .collect(Collectors.toList());
    }

    // ---------- Empréstimo / Devolução ----------
    public Emprestimo realizarEmprestimo(int idLivro, Cliente cliente) {
        Livro livro = buscarLivroPorId(idLivro)
                .orElseThrow(() -> new IllegalArgumentException("Livro não encontrado."));
        if (!livro.isDisponivel()) {
            throw new IllegalStateException("Livro indisponível para empréstimo.");
        }
        livro.setDisponivel(false);
        Emprestimo e = new Emprestimo(proximoIdEmprestimo++, livro, cliente);
        emprestimos.add(e);
        return e;
    }

    public Emprestimo devolver(int idEmprestimo) {
        Emprestimo e = emprestimos.stream()
                .filter(x -> x.getId() == idEmprestimo)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Empréstimo não encontrado."));
        if (e.isDevolvido()) throw new IllegalStateException("Empréstimo já devolvido.");
        e.setDataDevolucao(LocalDateTime.now());
        e.getLivro().setDisponivel(true);
        return e;
    }

    // ---------- Dados de exemplo ----------
    public void seed() {
        Autor machado = cadastrarAutor("Machado de Assis", LocalDate.of(1839, 6, 21));
        Autor orwell  = cadastrarAutor("George Orwell",  LocalDate.of(1903, 6, 25));
        Autor tolkien = cadastrarAutor("J.R.R. Tolkien",  LocalDate.of(1892, 1, 3));

        cadastrarLivro("Dom Casmurro", machado);
        cadastrarLivro("Memórias Póstumas", machado);
        cadastrarLivro("1984", orwell);
        cadastrarLivro("A Revolução dos Bichos", orwell);
        cadastrarLivro("O Hobbit", tolkien);
        cadastrarLivro("O Senhor dos Anéis", tolkien);
    }
}