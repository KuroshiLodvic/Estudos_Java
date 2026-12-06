package laboratorio04;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import Lab01.Livro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LivroTest {
    
    private Livro livro1;
    private Livro livro2;
    
    /**
     * Configuração executada antes de cada teste.
     * Redireciona a saída System.out para capturar mensagens.
     */
    @BeforeEach
    public void setUp() {     
        livro1 = new Livro(
            "O Senhor dos Anéis",
            "J.R.R. Tolkien",
            "978-85-325-2865-0",
            1954,
            1216,
            "Fantasia"
        );
        
        livro2 = new Livro();
        livro2.titulo = "Dom Casmurro";
        livro2.autor = "Machado de Assis";
        livro2.isbn = "978-85-325-2865-0";
        livro2.anoPublicacao = 1899;
        livro2.quantidadePaginas = 256;
        livro2.genero = "Romance";
    }
       
    // ========== TESTES DE CONSTRUTORES ==========
    
    @Test
    public void testConstrutorPadrao() {
        Livro livro = new Livro();
        assertTrue(livro.disponivel);
        assertNull(livro.titulo);
        assertNull(livro.autor);
        assertEquals(0, livro.anoPublicacao);
        assertEquals(0, livro.quantidadePaginas);
        assertNull(livro.genero);
        assertNull(livro.isbn);
    }
    
    @Test
    public void testConstrutorParametrizado() {
        assertEquals("O Senhor dos Anéis", livro1.titulo);
        assertEquals("J.R.R. Tolkien", livro1.autor);
        assertEquals("978-85-325-2865-0", livro1.isbn);
        assertEquals(1954, livro1.anoPublicacao);
        assertEquals(1216, livro1.quantidadePaginas);
        assertEquals("Fantasia", livro1.genero);
        assertTrue(livro1.disponivel);
    }
    
    @Test
    public void testConstrutorParametrizadoDisponivelTrue() {
        assertTrue(livro1.disponivel);
    }
    
    // ========== TESTES DE MÉTODOS DE NEGÓCIO ==========
    
    @Test
    public void testEmprestarQuandoDisponivel() {
        // Livro1 está disponível (true)
        //livro1.emprestar();
        
        // Verifica se o estado mudou
        assertTrue(livro1.disponivel);
        
        // Verifica se a mensagem correta foi impressa
        String msgEsperada = "Livro " + livro1.titulo + " pode ser emprestado!";
        assertEquals(msgEsperada, livro1.emprestar());
    }
    
    @Test
    public void testEmprestarQuandoIndisponivel() {
        // Primeiro empresta para ficar indisponível
        livro1.emprestar();
        
        // Tenta emprestar novamente
        livro1.emprestar();
        
        // Verifica se o estado continua indisponível
        assertFalse(livro1.disponivel);
        
        // Verifica se a mensagem de erro foi impressa
        String msgEsperada = "Livro " + livro1.titulo + " NÃO pode ser emprestado!";
        assertEquals(msgEsperada, livro1.emprestar());
    }
    
    @Test
    public void testDevolverQuandoIndisponivel() {
        // Primeiro empresta para ficar indisponível
        livro1.emprestar();
        
        // Devolve o livro
        // Verifica se a mensagem correta foi impressa
        String msgEsperada = "Livro " + livro1.titulo + " pode ser devolvido!";
        assertEquals(msgEsperada, livro1.devolver());
        
        // Verifica se o estado mudou para disponível
        assertTrue(livro1.disponivel);
    }
    
    @Test
    public void testDevolverQuandoDisponivel() {
        // Livro1 já está disponível (true)
        livro1.devolver();
        
        // Verifica se o estado continua disponível
        assertTrue(livro1.disponivel);
        
        // Verifica se a mensagem de erro foi impressa
        String msgEsperada = "Livro " + livro1.titulo + " NÃO pode ser devolvido!";
        assertEquals(msgEsperada, livro1.devolver());
    }
    
    @Test
    public void testEmprestarLivro2Disponivel() {
        // Livro2 foi criado com construtor padrão, disponível = true
        assertTrue(livro2.disponivel);
        
        String msgEsperada = "Livro " + livro2.titulo + " pode ser emprestado!";
        assertEquals(msgEsperada, livro2.emprestar());
    }
    
    @Test
    public void testCicloCompletoEmprestimoDevolucao() {
        // Estado inicial: disponível
        assertTrue(livro1.disponivel);
        
        // Emprestar
        livro1.emprestar();
        assertFalse(livro1.disponivel);
        
        // Devolver
        String msgEsperada = "Livro " + livro1.titulo + " pode ser devolvido!";
        assertEquals(msgEsperada, livro1.devolver());
        
        assertTrue(livro1.disponivel);
    }
    
    // ========== TESTES DE MÉTODOS DE EXIBIÇÃO ==========
    
    @Test
    public void testExibirDetalhesDisponivel() {
        String detalhes = livro1.exibirDetalhes();
        assertTrue(detalhes.contains("Título: O Senhor dos Anéis"));
        assertTrue(detalhes.contains("Autor: J.R.R. Tolkien"));
        assertTrue(detalhes.contains("Ano: 1954"));
        assertTrue(detalhes.contains("Status: Disponível"));
    }
    
    @Test
    public void testExibirDetalhesEmprestado() {
        // Empresta o livro
        livro1.emprestar();
        
        String detalhes = livro1.exibirDetalhes();
        assertTrue(detalhes.contains("Título: O Senhor dos Anéis"));
        assertTrue(detalhes.contains("Autor: J.R.R. Tolkien"));
        assertTrue(detalhes.contains("Ano: 1954"));
        assertTrue(detalhes.contains("Status: Emprestado"));
    }
    
    @Test
    public void testExibirDetalhesLivro2() {
        String detalhes = livro2.exibirDetalhes();
        assertTrue(detalhes.contains("Título: Dom Casmurro"));
        assertTrue(detalhes.contains("Autor: Machado de Assis"));
        assertTrue(detalhes.contains("Ano: 1899"));
        assertTrue(detalhes.contains("Status: Disponível"));
    }
    
    // ========== TESTES DE ACESSO DIRETO A ATRIBUTOS ==========
    
    @Test
    public void testAcessoDiretoAtributos() {
        // Testando acesso direto aos atributos (sem getters)
        livro1.titulo = "O Hobbit";
        livro1.autor = "J.R.R. Tolkien";
        livro1.anoPublicacao = 1937;
        livro1.genero = "Fantasia";
        livro1.quantidadePaginas = 310;
        livro1.isbn = "978-85-325-2865-1";
        livro1.disponivel = true;
        
        assertEquals("O Hobbit", livro1.titulo);
        assertEquals("J.R.R. Tolkien", livro1.autor);
        assertEquals(1937, livro1.anoPublicacao);
        assertEquals("Fantasia", livro1.genero);
        assertEquals(310, livro1.quantidadePaginas);
        assertEquals("978-85-325-2865-1", livro1.isbn);
        assertTrue(livro1.disponivel);
    }
    
    // ========== TESTES DE CENÁRIOS COMPLEXOS ==========
    
    @Test
    public void testCenarioMultiplosLivros() {
        Livro livroA = new Livro("Livro A", "Autor A", "123", 2000, 100, "Ficção");
        Livro livroB = new Livro("Livro B", "Autor B", "456", 2001, 200, "Não-ficção");
        
        // Ambos disponíveis
        assertTrue(livroA.disponivel);
        assertTrue(livroB.disponivel);
        
        // Empresta livro A
        livroA.emprestar();
        assertFalse(livroA.disponivel);
        assertTrue(livroB.disponivel);
        
        // Tenta emprestar livro A novamente (falha)
        //livroA.emprestar();
        String output = "Livro Livro A NÃO pode ser emprestado!";
        assertEquals(output, livroA.emprestar());
        
        // Devolve livro A
        //livroA.devolver();
        assertFalse(livroA.disponivel);
        output = "Livro Livro A pode ser devolvido!";
        assertEquals(output, livroA.devolver());
        
        // Empresta livro B
        livroB.emprestar();
        assertFalse(livroB.disponivel);
    }
    
    @Test
    public void testCenarioModificarAtributos() {
        // Modificar atributos diretamente
        livro1.titulo = "O Senhor dos Anéis - Edição Especial";
        livro1.anoPublicacao = 2000;
        livro1.genero = "Fantasia Épica";
        
        assertEquals("O Senhor dos Anéis - Edição Especial", livro1.titulo);
        assertEquals(2000, livro1.anoPublicacao);
        assertEquals("Fantasia Épica", livro1.genero);
        
        // Verifica se o estado permanece o mesmo
        assertTrue(livro1.disponivel);
    }
    
}