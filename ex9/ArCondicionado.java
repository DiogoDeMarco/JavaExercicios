package ex9;

public class ArCondicionado {
    private float temperaturaAtual;

    public void cadastrar(float temperaturaAtual) {
        this.temperaturaAtual = temperaturaAtual;
    }

    public void aumentarTemperatura(){
        temperaturaAtual+=1;
        
    }

    public  void diminuirTemperatura(){
        temperaturaAtual-=1;
        
    }

    public void exibirTemp() {
        if (temperaturaAtual < 16) {
            temperaturaAtual +=1;
            System.out.print("A temperatura mínima é 16 Graus");

        } else if (temperaturaAtual >30) {
            temperaturaAtual +=1;
            System.out.print("A temperatura máxima é 30 Graus");

        } else {
            System.out.print("A temperatura atual é: "+temperaturaAtual);
        }

        

    }
}
