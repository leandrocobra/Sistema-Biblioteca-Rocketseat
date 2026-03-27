import java.time.LocalDate;

public class Livro {
    private int id;
    private String titulo;
    private Autor autor;
    private DisponibilidadeLivro disponibilidadeLivro = DisponibilidadeLivro.DISPONIVEL;
    private LocalDate dataCadastro = LocalDate.now();
    private LocalDate dataDevolução;

    public Livro(int id, String titulo, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public DisponibilidadeLivro getDisponibilidadeLivro() {
        return disponibilidadeLivro;
    }

    public void setDisponibilidadeLivro(DisponibilidadeLivro disponibilidadeLivro) {
        this.disponibilidadeLivro = disponibilidadeLivro;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public LocalDate getDataDevolução() {
        return dataDevolução;
    }

    public void setDataDevolução(LocalDate dataDevolução) {
        this.dataDevolução = dataDevolução;
    }
}
