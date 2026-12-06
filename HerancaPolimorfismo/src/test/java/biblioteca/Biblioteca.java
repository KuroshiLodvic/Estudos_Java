package biblioteca;

/**
 * Classe que gerencia os itens da biblioteca.
 * 
 * @author Alexandre
 * @version 1.0
 */
public class Biblioteca {
    // ========== ATRIBUTOS ==========
    String nome;
    ItemBiblioteca[] itens;
    int contador;
    
    // ========== CONSTRUTORES ==========
    
    /**
     * Construtor padrão.
     */
    public Biblioteca() {
        this.nome = "Biblioteca Central";
        this.itens = new ItemBiblioteca[20];
        this.contador = 0;
    }
    
    /**
     * Construtor parametrizado.
     * 
     * @param nome Nome da biblioteca
     */
    public Biblioteca(String nome) {
        this.nome = nome;
        this.itens = new ItemBiblioteca[20];
        this.contador = 0;
    }
    
    // ========== MÉTODOS ==========
    
    /**
     * Adiciona um item à biblioteca.
     * 
     * @param item Item a ser adicionado
     * @return Mensagem de sucesso ou erro
     */
    public String adicionarItem(ItemBiblioteca item) {
        if (contador < itens.length) {
            itens[contador] = item;
            contador++;
            return "✅ Item adicionado: " + item.toString();
        } else {
            return "❌ Biblioteca cheia! Não é possível adicionar mais itens.";
        }
    }
    
    /**
     * Lista todos os itens da biblioteca.
     * 
     * @return String com a lista de itens
     */
    public String listarTodosItens() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n📚 === TODOS OS ITENS DA ").append(nome.toUpperCase()).append(" ===\n");
        
        if (contador == 0) {
            sb.append("   Nenhum item cadastrado.");
            return sb.toString();
        }
        
        for (int i = 0; i < contador; i++) {
            sb.append((i + 1)).append(". ").append(itens[i].toString()).append("\n");
        }
        return sb.toString();
    }
    
    /**
     * Lista apenas os itens disponíveis.
     * 
     * @return String com a lista de itens disponíveis
     */
    public String listarItensDisponiveis() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n✅ === ITENS DISPONÍVEIS ===\n");
        
        boolean encontrou = false;
        for (int i = 0; i < contador; i++) {
            if (itens[i].disponivel) {
                sb.append("   ").append(itens[i].toString()).append("\n");
                encontrou = true;
            }
        }
        
        if (!encontrou) {
            sb.append("   Nenhum item disponível no momento.");
        }
        return sb.toString();
    }
    
    /**
     * Busca um item pelo código.
     * 
     * @param codigo Código do item
     * @return Item encontrado ou null
     */
    public ItemBiblioteca buscarItemPorCodigo(int codigo) {
        for (int i = 0; i < contador; i++) {
            if (itens[i].codigo == codigo) {
                return itens[i];
            }
        }
        return null;
    }
    
    /**
     * Busca itens pelo título (contém).
     * 
     * @param titulo Título ou parte do título
     * @return Array de itens encontrados
     */
    public ItemBiblioteca[] buscarItemPorTitulo(String titulo) {
        ItemBiblioteca[] resultado = new ItemBiblioteca[contador];
        int encontrados = 0;
        
        for (int i = 0; i < contador; i++) {
            if (itens[i].titulo.toLowerCase().contains(titulo.toLowerCase())) {
                resultado[encontrados] = itens[i];
                encontrados++;
            }
        }
        
        // Retorna apenas os itens encontrados
        ItemBiblioteca[] finalResult = new ItemBiblioteca[encontrados];
        for (int i = 0; i < encontrados; i++) {
            finalResult[i] = resultado[i];
        }
        return finalResult;
    }
    
    /**
     * Realiza empréstimo de um item.
     * 
     * @param codigo Código do item
     * @return Mensagem do resultado da operação
     */
    public String emprestarItem(int codigo) {
        ItemBiblioteca item = buscarItemPorCodigo(codigo);
        if (item != null) {
            return item.emprestar();
        } else {
            return "❌ Item com código " + codigo + " não encontrado!";
        }
    }
    
    /**
     * Realiza devolução de um item.
     * 
     * @param codigo Código do item
     * @return Mensagem do resultado da operação
     */
    public String devolverItem(int codigo) {
        ItemBiblioteca item = buscarItemPorCodigo(codigo);
        if (item != null) {
            return item.devolver();
        } else {
            return "❌ Item com código " + codigo + " não encontrado!";
        }
    }
    
    /**
     * Exibe detalhes de um item.
     * 
     * @param codigo Código do item
     * @return Detalhes do item ou mensagem de erro
     */
    public String exibirDetalhesItem(int codigo) {
        ItemBiblioteca item = buscarItemPorCodigo(codigo);
        if (item != null) {
            return item.exibirDetalhes();
        } else {
            return "❌ Item com código " + codigo + " não encontrado!";
        }
    }
    
    /**
     * Retorna o número de itens cadastrados.
     * 
     * @return Quantidade de itens
     */
    public int getQuantidadeItens() {
        return contador;
    }
}