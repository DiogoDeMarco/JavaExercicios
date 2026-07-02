package desafioextra;

public class Veiculo {

    private String placa;
    private String modelo;
    private int ano;
    private boolean disponivel;

    public void cadastrar(String placa, String modelo, int ano) {
        this.placa = placa;
        this.modelo = modelo;
        this.ano = ano;
        this.disponivel = true;
    }

    public void alugarVeiculo() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Veículo alugado com sucesso!");
        } else {
            System.out.println("Veículo indisponível.");
        }
    }

    public void devolverVeiculo() {
        disponivel = true;
        System.out.println("Veículo devolvido com sucesso!");
    }

    public void listarInformacoes() {
        System.out.println("Placa: " + placa);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);

        if (disponivel) {
            System.out.println("Status: Disponível");
        } else {
            System.out.println("Status: Alugado");
        }
    }
}