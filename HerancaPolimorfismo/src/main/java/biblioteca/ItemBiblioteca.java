package biblioteca;

public class ItemBiblioteca {
    // Atributos
    public String titulo;
    public String autor;
    public int anoPublicacao;
    public boolean disponivel = true;
    public int codigo;

    // Construtores
    public ItemBiblioteca(){}


    public ItemBiblioteca(String titulo, String autor, int anoPublicacao, int codigo){
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.codigo = codigo;
    }

    // Métodos

    public String disponibilidade(){
        if (disponivel){
            return "Disponível";
        }
        return "Emprestado";
    }
    public String emprestar(){
        if(disponivel){
            disponivel = false;
            return "Empréstimo realizado com sucesso!";
        }
        return "NÃO é possível emprestar!";
    }

    public String devolver(){
        if(!disponivel){
            disponivel = true;
            return "Devolução realizada com sucesso!";
        }
        return "NÃO é possível devolver!";
    }
    public String exibirDetalhes(){
        return String.format("[%s] Título: %s - Autor: %s - Ano: %d - Status: %s", this.codigo, this.titulo, this.autor, this.anoPublicacao, disponibilidade());
    }
    public String toString(){
        return String.format("Codigo: %s - Título: %s",  this.codigo, this.titulo);
    }
}
