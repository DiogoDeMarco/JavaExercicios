package desafio1;

public class Main {

	public static void main(String[] args) {

        Livro livro1 = new Livro();
        livro1.cadastrar("Dom Casmurro", "Machado de Assis", 3);

        Livro livro2 = new Livro();
        livro2.cadastrar("O Hobbit", "J.R.R. Tolkien", 2);

        Usuario usuario = new Usuario();
        usuario.cadastrar("Guilherme", "2025001");

        System.out.println("=== USUÁRIO ===");
        usuario.exibirUsuario();

        System.out.println("\n=== ESTOQUE INICIAL ===");
        livro1.exibirLivro();
        livro2.exibirLivro();

        System.out.println("\n=== EMPRÉSTIMOS ===");
        livro1.emprestarLivro();
        livro2.emprestarLivro();

        System.out.println("\n=== DEVOLUÇÃO ===");
        livro1.devolverLivro();

        System.out.println("\n=== ESTOQUE ATUALIZADO ===");
        livro1.exibirLivro();
        livro2.exibirLivro();


	}

}