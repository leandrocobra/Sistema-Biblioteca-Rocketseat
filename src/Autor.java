import java.time.LocalDate;

public class Autor {
    private int id;
    private String autor;
    private LocalDate dataNascimento;

    public Autor(int id, String autor, LocalDate dataNascimento) {
        this.id = id;
        this.autor = autor;
        this.dataNascimento = dataNascimento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
}
