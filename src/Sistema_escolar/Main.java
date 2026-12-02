package Sistema_escolar;

public class Main {
    static void main(String[] args) {

        Aluno aluno1 = new Aluno(19, "Isaque", 10);
        Aluno aluno2 = new Aluno(18, "Julia", 5);

        Docente docente1 = new Docente(33, "Rafa", "Matemática");
        Docente docente2 = new Docente(44, "Gabriela", "Biologia");


        aluno1.exibirDados();
        aluno2.exibirDados();

        docente1.exibirDados();
        docente2.exibirDados();


    }
}
