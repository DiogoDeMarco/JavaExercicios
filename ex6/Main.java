package ex6;

public class Main {

    public static void main(String[] args) {

        Carro carro = new Carro();

        carro.cadastrar("SW4", "Toyota", 10);

        carro.acelerar();
        carro.acelerar();
        carro.acelerar();
        carro.frear();
        carro.exbirVelocidade();
    }
}