package ex4;

public class Main {
    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario("Diogo", 8000.0);

        funcionario.aumentarSalario(15);
        funcionario.exibirDados();
    }
}