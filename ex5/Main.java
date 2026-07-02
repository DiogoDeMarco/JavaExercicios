package ex5;

public class Main {
 
	public static void main(String[] args) {
		
		Livro livro = new Livro();
		
		livro.cadastrar("Dom Casmurro", "Machado de Assis");
		
		livro.exibirInformacoes();
		
		System.out.println();
		
		livro.emprestar();
		
		livro.exibirInformacoes();
		
		System.out.println();
		
		livro.emprestar();
		
		System.out.println();
		
		livro.devolver();
		
		livro.exibirInformacoes();
	}
 
}