package biblioteca;

public class Livro extends ItemBiblioteca{
    // Atributos
    String isbn;
    int quantidadePaginas;
    String genero;

    // Construtores
    public Livro(){
        this.disponivel = true;
    }

    public Livro(String titulo, String autor, int anoPublicacao, int codigo, String isbn, int quantidadePaginas, String genero){
        super(titulo, autor, anoPublicacao, codigo);
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.codigo = codigo;
        this.isbn = isbn;
        this.quantidadePaginas = quantidadePaginas;
        this.genero = genero;
    }

    @Override
    public String emprestar(){
        if(disponivel){
            disponivel = false;
            return String.format("Livro %s emprestado. Prazo de devolução: 7 dias", this.titulo);
        }
        return String.format("Livro %s NÃO está disponível para empréstimo.", this.titulo);
    }

    @Override
    public String devolver(){
        if(!disponivel){
            disponivel = true;
            return String.format("Livro %s pode ser devolvido", this.titulo);
        }
        return String.format("Livro %s NÃO pode ser devolvido", this.titulo);
    }

    @Override
    public String exibirDetalhes(){
        return String.format("[%d] Livro Título: %s - Autor: %s - Ano: %d - Gênero: %s - ISBN: %s - Páginas: %d - Status: %s", this.codigo, this.titulo, this.autor, this.anoPublicacao, this.genero, this.isbn, this.quantidadePaginas, disponibilidade());
    }

    @Override
    public String toString(){
        return String.format("[%d] Livro %s de %s", this.codigo, this.titulo, this.autor);
    }
}
