import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    List<Livro> livros = new ArrayList<>();
    List<Autor> autores = new ArrayList<>();
    List<Emprestimo> emprestimos = new ArrayList<>();

    public Biblioteca(){
        carregarAutores();
        carregarLivros();
    }


    public List<Livro> carregarLivros(){
        livros.add(new Livro(1, "Dom Casmurro", carregarAutores().get(0)));
        livros.add(new Livro(2, "1984", carregarAutores().get(1)));
        livros.add(new Livro(3, "Orgulho e Preconceito", carregarAutores().get(2)));
        livros.add(new Livro(4, "Crime e Castigo", carregarAutores().get(3)));
        livros.add(new Livro(5, "O Pequeno Príncipe", carregarAutores().get(4)));
        return livros;
    }

    public List<Autor> carregarAutores(){
        autores.add(new Autor(1, "Machado de Assis", LocalDate.of(1839, 6, 21)));
        autores.add(new Autor(2, "George Orwell", LocalDate.of(1903, 6, 25)));
        autores.add(new Autor(3, "Jane Austen", LocalDate.of(1775, 12, 16)));
        autores.add(new Autor(4, "Fiódor Dostoiévski", LocalDate.of(1821, 11, 11)));
        autores.add(new Autor(5, "Antoine de Saint-Exupéry", LocalDate.of(1900, 6, 29)));
         return autores;

     }

    public Emprestimo realizarEmprestimo(int livroId, String nomeCliente){
        for (Livro livro : livros){
            if (livro.getId() == livroId &&
                livro.getDisponibilidadeLivro() == DisponibilidadeLivro.DISPONIVEL){

                livro.setDisponibilidadeLivro(DisponibilidadeLivro.INDISPONIVEL);

                int emprestimoId = emprestimos.size() + 1;
                Emprestimo emprestimo = new Emprestimo(emprestimoId, livro, nomeCliente, LocalDate.now());

                emprestimos.add(emprestimo);
                return emprestimo;
            }
        }
        return null;
    }

    public void listarLivros() {
        System.out.println("====LISTA DE LIVROS====");
        for (Livro livro : livros){
            if (livro.getDisponibilidadeLivro() == DisponibilidadeLivro.DISPONIVEL){
                System.out.println("ID: " + livro.getId());
                System.out.println("TITULO: " + livro.getTitulo());
                System.out.println("AUTOR: " + livro.getAutor().getAutor());
                System.out.println("=====================");
            }
        }
    }
}

