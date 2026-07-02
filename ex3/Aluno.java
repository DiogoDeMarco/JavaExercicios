package ex3;

public class Aluno {
    private String nome;
    private float nota;
    private float nota2;

    public Aluno(String nome, float nota, float nota2) {
        this.nome = nome;
        this.nota = nota;
        this.nota2 = nota2;
    }

    public float calcularMedia() {
        float media = (nota + nota2) / 2;

        System.out.println("Aluno: " + nome);
        System.out.println("Média: " + media);

        return media;
    }

    public void verificarSituacao(float media) {
        if (media >= 7) {
            System.out.println("Aluno está Aprovado!");
        } else {
            System.out.println("Aluno está Reprovado!");
        }
    }
}