package Sistema_escolar;

public class Aluno extends Pessoa {

    private double nota;

    public Aluno(int idade, String nome, double nota) {
        super(idade, nome);
        this.nota = nota;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public void exibirDados() {
        System.out.println("Aluno(a): " + getNome() + " - Idade: " + getIdade() + " - Nota: " + nota);
    }


}
