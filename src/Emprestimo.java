import java.time.LocalDateTime;

public class Emprestimo {
    private final int id;
    private final Livro livro;
    private final Cliente cliente;
    private final LocalDateTime dataEmprestimo;
    private LocalDateTime dataDevolucao; // null = ainda não devolvido

    public Emprestimo(int id, Livro livro, Cliente cliente) {
        this.id = id;
        this.livro = livro;
        this.cliente = cliente;
        this.dataEmprestimo = LocalDateTime.now();
    }

    public int getId() { return id; }
    public Livro getLivro() { return livro; }
    public Cliente getCliente() { return cliente; }
    public LocalDateTime getDataEmprestimo() { return dataEmprestimo; }
    public LocalDateTime getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(LocalDateTime dataDevolucao) { this.dataDevolucao = dataDevolucao; }

    public boolean isDevolvido() { return dataDevolucao != null; }

    @Override
    public String toString() {
        return String.format("Empréstimo #%d | %s -> %s | %s | devolução: %s",
                id, livro.getTitulo(), cliente.getNome(),
                dataEmprestimo,
                dataDevolucao == null ? "pendente" : dataDevolucao.toString());
    }
}