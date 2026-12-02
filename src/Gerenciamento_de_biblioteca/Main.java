package Gerenciamento_de_biblioteca;

public class Main {
    static void main(String[] args) {

        Livro livro = new Livro(1967, "A Revolução dos Bichos", "George Orwell");
        Revista revista = new Revista(2021, "Ciência Hoje", 318);
        Ebook ebook = new Ebook(2015, "O Pequeno Príncipe", "EPUB");

        livro.exibirDados();
        revista.exibirDados();
        ebook.exibirDados();


    }
}