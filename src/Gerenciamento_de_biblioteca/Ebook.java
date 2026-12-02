package Gerenciamento_de_biblioteca;

public class Ebook extends Midia {

    private String formato;

    public Ebook(int anoPublicacao, String titulo, String formato) {
        super(anoPublicacao, titulo);
        formato = formato;

    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        formato = formato;
    }


    public void exibirDados() {
        System.out.println("Código: " + gerarCodigo() + " | Ebook: \"" + getTitulo() + "\" - Formato: " + formato);
    }


}
