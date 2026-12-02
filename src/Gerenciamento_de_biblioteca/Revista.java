package Gerenciamento_de_biblioteca;

public class Revista extends Midia {

    private int edicao;

    public Revista(int anoPublicacao, String titulo, int edicao) {
        super(anoPublicacao, titulo);
        this.edicao = edicao;
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }

    public void exibirDados() {
        System.out.println("Código: " + gerarCodigo() + " | Revista: \"" + getTitulo() + "\" - Edição: " + edicao);
    }

}
