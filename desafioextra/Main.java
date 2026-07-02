package desafioextra;

public class Main {

    public static void main(String[] args) {

        Veiculo veiculo = new Veiculo();

        veiculo.cadastrar("ABC-1234", "Toyota Corolla", 2022);

        System.out.println("=== DADOS INICIAIS ===");
        veiculo.listarInformacoes();

        System.out.println("\n=== ALUGANDO ===");
        veiculo.alugarVeiculo();
        veiculo.listarInformacoes();

        System.out.println("\n=== TENTANDO ALUGAR NOVAMENTE ===");
        veiculo.alugarVeiculo();

        System.out.println("\n=== DEVOLVENDO ===");
        veiculo.devolverVeiculo();
        veiculo.listarInformacoes();
    }
}