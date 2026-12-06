package biblioteca;

public class TCC extends ItemBiblioteca {
    // Atributos
    String curso;
    String orientador;
    String area;

    // Construtores
    public TCC(){
        this.disponivel = true;
    }

    TCC(String titulo, String autor, int anoPublicacao, int codigo, String curso, String orientador, String area) {
        super(titulo, autor, anoPublicacao, codigo);
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.codigo = codigo;
        this.curso = curso;
        this.orientador = orientador;
        this.area = area;
    }

    @Override
    public String emprestar(){
        if(disponivel){
            disponivel = false;
            return String.format("Trabalho de Conclusão de Curso %s emprestado. Prazo de devolução: 15 dias", this.titulo);
        }
        return String.format("Trabalho de Conclusão de Curso %s NÃO está disponível para empréstimo.", this.titulo);
    }
    @Override
    public String devolver(){
        if(!disponivel){
            disponivel = true;
            return String.format("Trabalho de Conclusão de Curso %s pode ser devolvido", this.titulo);
        }
        return String.format("Trabalho de Conclusão de Curso %s NÃO pode ser devolvido", this.titulo);
    }

    @Override
    public String exibirDetalhes(){
        return String.format("[%d] TCC Título: %s - Autor: %s - Orientador: %s - Curso: %s - Ano: %d - Área: %s - Status: %s", this.codigo, this.titulo, this.autor, this.orientador, this.curso, this.anoPublicacao, this.area, disponibilidade());
    }

    @Override
    public String toString(){
        return String.format("[%d] TCC %s de %s, orientado por %s", this.codigo, this.titulo, this.autor, this.orientador);
    }
}
