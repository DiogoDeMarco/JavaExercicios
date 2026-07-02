package ex4;
public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public void aumentarSalario(double percentual) {
        double salarioAntigo = salario;
        salario += salario * percentual / 100;

        System.out.println("Salário antigo: R$ " + salarioAntigo);
        System.out.println("Salário novo: R$ " + salario);
    }

    public double calcularSalarioAnual() {
        return salario * 12;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário atual: R$ " + salario);
        System.out.println("Salário anual: R$ " + calcularSalarioAnual());
    }
}