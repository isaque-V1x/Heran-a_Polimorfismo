package Sistema_escolar;

public class Docente extends Pessoa {

    private String disciplina;

    public Docente(int idade, String nome, String diciplina) {
        super(idade, nome);
        this.disciplina = diciplina;
    }

    public String getDiciplina() {
        return disciplina;
    }

    public void setDiciplina(String diciplina) {
        this.disciplina = diciplina;
    }

    public void exibirDados() {
        System.out.println("Docente: " + getNome() + " - Idade: " + getIdade() + " - Disciplina: " + disciplina);
    }

}
