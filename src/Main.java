import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        int opcao;
        do {
            System.out.println("======BIBLIOTECA======");
            System.out.println("Deseja ver a lista de livros?");
            System.out.println("Digite 1 para SIM e ou 2 para NÃO.");
            opcao = scanner.nextInt();
            if (opcao == 1) {
                biblioteca.listarLivros();
                System.out.print("Digite o ID de algum livro que deseja realizar empréstimo ou 0 para sair: ");
                int livroID = scanner.nextInt();
                scanner.nextLine();
                if (livroID == 0){
                    return;
                }else{
                    System.out.print("Digite seu nome: ");
                    String nome = scanner.nextLine();

                    Emprestimo emprestimo = biblioteca.realizarEmprestimo(livroID, nome);

                    if (emprestimo == null){
                        System.out.println("ID não corresponde a nenhum livro disponivel!");
                    }else {
                        System.out.println("Empréstimo realizado com sucesso!");
                    }
                }
            }
        } while (opcao != 2);
    }
}