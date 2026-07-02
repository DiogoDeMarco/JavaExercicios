package ex8;

public class Retangulo {
    
     private float largura;
    private float altura;

    public void cadastrar(float largura, float altura){
        this.largura = largura;
        this.altura = altura;
    }
    

    public float  calcularArea() {
       return largura * altura;
    }

    public float calcularPerimetro() {
        return 2 * (largura+altura);
    }

    public void exibirInfo() {
        System.out.println("A área do seu retangulo é: "+calcularArea()+"cm");
        System.out.println("O perimetro do seu retangulo é: "+calcularPerimetro()+"cm");
    }
}
