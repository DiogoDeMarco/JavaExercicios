package ex3;

public class Main {
    public static void main(String[] args) {

        Aluno aluno = new Aluno("Diogo", 8.5f, 7.5f);
        float media = aluno.calcularMedia();

        aluno.verificarSituacao(media);
    }
}