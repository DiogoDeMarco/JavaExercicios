package ex10;

public class Main {
    public static void main(String[] args) {

        Celular celular = new Celular();
        celular.cadastrar("Iphone 16", 50);
        

        celular.carregar();
        celular.mostrarBateria();
    }
}
