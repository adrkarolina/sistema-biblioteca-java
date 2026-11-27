import java.time.LocalDateTime;

public class Livro {
    private final int id;
    private String titulo;
    private Autor autor;
   private boolean disponivel;
   private final LocalDateTime dataCadastro;
   private LocalDateTime dataAtualizacao;

    public Livro(int id, String titulo, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
        this.dataCadastro = LocalDateTime.now();
        this.dataAtualizacao = LocalDateTime.now();
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return String.format("[%d] %-30s — %-20s (%s)",
                id, titulo, autor.getNome(),
                disponivel ? "disponível" : "emprestado");
    }
}
