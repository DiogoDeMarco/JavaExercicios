package ex6;

public class Carro {
    private String modelo;
    private String marca;
    private int velocidadeAtual;

    public void cadastrar(String modelo, String marca, int velocidadeAtual) {
        this.modelo = modelo;
        this.marca = marca;
        this.velocidadeAtual = velocidadeAtual;
    }

    public void acelerar() {
        velocidadeAtual += 10;
    }
	public void frear() {
        velocidadeAtual -= 10;
    }
	public void exbirVelocidade() {
        System.out.println("Sua velocidade é: " + velocidadeAtual + " Km/h");
    }
}
