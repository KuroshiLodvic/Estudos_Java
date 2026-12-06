package aula04.lab.biblioteca;

public class Livro {
    //Atributos
    public String titulo;
    public String autor;
    public String isbn;
    public int anoPublicacao;
    public boolean disponivel;
    public int quantidadePaginas;
    public String genero;

    //Construtores
    public Livro(){
        disponivel = true;
    }

    public Livro(String titulo, String autor, String isbn, int anoPublicacao, int quantidadePaginas, String genero){
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.quantidadePaginas = quantidadePaginas;
        this.genero = genero;
        disponivel = true;
    }

    //Métodos

    private String status(){
        if(disponivel){
            return "Disponível";
        }
        return "Emprestado";
    }

    public String emprestar(){
        if (disponivel) {
            disponivel = false;
            return String.format("Livro %s pode ser emprestado!", titulo);
        }
        return String.format("Livro %s NÃO pode ser emprestado!", titulo);
    }

    public String devolver(){
        if (!disponivel) {
            disponivel = true;
            return String.format("Livro %s pode ser devolvido!", titulo);
        }
        return String.format("Livro %s NÃO pode ser devolvido!", titulo);
    }

    public String exibirDetalhes(){
        return String.format("Título: %s - Autor: %s - Ano: %d - Status: %s", titulo, autor, anoPublicacao, status());
    }
}
