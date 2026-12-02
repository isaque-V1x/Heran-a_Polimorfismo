package Gerenciamento_de_biblioteca;

public class Livro extends Midia {

    private String autor;

    public Livro(int anoPublicacao, String titulo, String autor) {
        super(anoPublicacao, titulo);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void exibirDados() {
        System.out.println("Código: " + gerarCodigo() + " | Livro: \"" + getTitulo() + "\" - Autor: " + autor);
    }

}
