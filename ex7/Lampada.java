package ex7;

public class Lampada {
    private boolean lampadaAcesa;

    public void cadastrar(boolean lampadaAcesa) {
        this.lampadaAcesa = lampadaAcesa;
    }

    boolean ligado = true;
    boolean desligado = false;

    public void acender() {
        boolean ligado;
        System.out.println("A luz esta acesa!");
    }

    public void apagar() {
        boolean desligado;
        System.out.print("A luz esta apagada!");
    }
}
