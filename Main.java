import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Livro> livros = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n===== BIBLIOTECA =====");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Emprestar livro");
            System.out.println("4 - Devolver livro");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Titulo: ");
                    String titulo = sc.nextLine();
                    System.out.print("Autor: ");
                    String autor = sc.nextLine();
                    livros.add(new Livro(titulo, autor));
                    System.out.println("Livro cadastrado!");
                    break;

                case 2:
                    if (livros.isEmpty()) {
                        System.out.println("Nenhum livro cadastrado.");
                    }
                    for (int i = 0; i < livros.size(); i++) {
                        Livro l = livros.get(i);
                        String status = l.isDisponivel() ? "Disponivel" : "Emprestado";
                        System.out.println(i + " - " + l.getTitulo() + " (" + l.getAutor() + ") - " + status);
                    }
                    break;

                case 3:
                    System.out.print("Numero do livro: ");
                    int e = sc.nextInt();
                    sc.nextLine();
                    if (e >= 0 && e < livros.size() && livros.get(e).isDisponivel()) {
                        livros.get(e).emprestar();
                        System.out.println("Livro emprestado!");
                    } else {
                        System.out.println("Livro invalido ou ja emprestado.");
                    }
                    break;

                case 4:
                    System.out.print("Numero do livro: ");
                    int d = sc.nextInt();
                    sc.nextLine();
                    if (d >= 0 && d < livros.size() && !livros.get(d).isDisponivel()) {
                        livros.get(d).devolver();
                        System.out.println("Livro devolvido!");
                    } else {
                        System.out.println("Livro invalido ou ja disponivel.");
                    }
                    break;

                case 0:
                    System.out.println("Ate logo!");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);

        sc.close();
    }
}
