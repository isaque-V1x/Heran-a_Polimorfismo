package Gerenciamento_de_biblioteca;

public class Midia {

    private String titulo;
    private int anoPublicacao;

    public Midia(int anoPublicacao, String titulo) {
        this.anoPublicacao = anoPublicacao;
        this.titulo = titulo;
    }

    public int getAno() {
        return anoPublicacao;
    }

    public String getTitulo() {
        return titulo;
    }

    public String gerarCodigo() {
        return "LIB-" + titulo.substring(0, 3) + anoPublicacao;
    }


}
