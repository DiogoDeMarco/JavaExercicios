package ex10;

public class Celular {
    private String modelo;
    private int bateria;

    public void cadastrar(String modelo, int bateria) {
        this.modelo = modelo;
        this.bateria = bateria;
    }

    boolean carregando = true;
    boolean usando = true;

    public void carregar() {
            bateria +=1;
    }

    public void usar() {
            bateria -=1;
    }

    public void mostrarBateria() {
        System.out.print(bateria);
    }
}
