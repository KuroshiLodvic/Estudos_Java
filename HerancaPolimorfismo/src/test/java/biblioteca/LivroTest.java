package biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para Livro usando JUnit.
 * 
 * @author Alexandre
 * @version 1.0
 */
public class LivroTest {
    
    private Livro livro;
    private Livro livro2;
    
    @BeforeEach
    public void setUp() {
        livro = new Livro(
            "O Senhor dos Anéis",
            "J.R.R. Tolkien",
            1954,
            1001,
            "978-85-325-2865-0",
            1216,
            "Fantasia"
        );
        
        livro2 = new Livro();
    }
    
    // ========== TESTES DE CONSTRUTORES ==========
    
    @Test
    public void testConstrutorPadrao() {
        assertTrue(livro2.disponivel);
    }
    
    @Test
    public void testConstrutorParametrizado() {
        assertEquals("O Senhor dos Anéis", livro.titulo);
        assertEquals("J.R.R. Tolkien", livro.autor);
        assertEquals(1954, livro.anoPublicacao);
        assertEquals(1001, livro.codigo);
        assertEquals("978-85-325-2865-0", livro.isbn);
        assertEquals(1216, livro.quantidadePaginas);
        assertEquals("Fantasia", livro.genero);
        assertTrue(livro.disponivel);
    }
    
    // ========== TESTES DE HERANÇA ==========
    
    @Test
    public void testHerancaItemBiblioteca() {
        assertTrue(livro instanceof ItemBiblioteca);
    }
    
    // ========== TESTES DO MÉTODO EMPRESTAR() - SOBRESCRITO ==========
    
    @Test
    public void testEmprestarQuandoDisponivel() {
        String resultado = livro.emprestar();
        assertEquals("Livro O Senhor dos Anéis emprestado. Prazo de devolução: 7 dias", resultado);
        assertFalse(livro.disponivel);
    }
    
    @Test
    public void testEmprestarQuandoIndisponivel() {
        livro.emprestar(); // Primeiro empresta
        String resultado = livro.emprestar();
        assertEquals("Livro O Senhor dos Anéis NÃO está disponível para empréstimo.", resultado);
        assertFalse(livro.disponivel);
    }
    
    // ========== TESTES DO MÉTODO DEVOLVER() - SOBRESCRITO ==========
    
    @Test
    public void testDevolverQuandoIndisponivel() {
        livro.emprestar(); // Primeiro empresta
        String resultado = livro.devolver();
        assertEquals("Livro O Senhor dos Anéis pode ser devolvido", resultado);
        assertTrue(livro.disponivel);
    }
    
    @Test
    public void testDevolverQuandoDisponivel() {
        String resultado = livro.devolver();
        assertEquals("Livro O Senhor dos Anéis NÃO pode ser devolvido", resultado);
        assertTrue(livro.disponivel);
    }
    
    // ========== TESTES DO MÉTODO EXIBIRDETALHES() - SOBRESCRITO ==========
    
    @Test
    public void testExibirDetalhesDisponivel() {
        String detalhes = livro.exibirDetalhes();
        String esperado = "[1001] Livro Título: O Senhor dos Anéis - Autor: J.R.R. Tolkien - Ano: 1954 - Gênero: Fantasia - ISBN: 978-85-325-2865-0 - Páginas: 1216 - Status: Disponível";
        assertEquals(esperado, detalhes);
    }
    
    @Test
    public void testExibirDetalhesEmprestado() {
        livro.emprestar();
        String detalhes = livro.exibirDetalhes();
        String esperado = "[1001] Livro Título: O Senhor dos Anéis - Autor: J.R.R. Tolkien - Ano: 1954 - Gênero: Fantasia - ISBN: 978-85-325-2865-0 - Páginas: 1216 - Status: Emprestado";
        assertEquals(esperado, detalhes);
    }
    
    // ========== TESTES DO MÉTODO TOSTRING() - SOBRESCRITO ==========
    
    @Test
    public void testToString() {
        String str = livro.toString();
        assertEquals("[1001] Livro O Senhor dos Anéis de J.R.R. Tolkien", str);
    }
    
    @Test
    public void testToStringLivro2() {
        livro2.titulo = "1984";
        livro2.autor = "George Orwell";
        livro2.codigo = 1002;
        String str = livro2.toString();
        assertEquals("[1002] Livro 1984 de George Orwell", str);
    }
    
    // ========== TESTES DE ACESSO DIRETO A ATRIBUTOS ==========
    
    @Test
    public void testAcessoDiretoAtributos() {
        livro.titulo = "O Hobbit";
        livro.autor = "J.R.R. Tolkien";
        livro.anoPublicacao = 1937;
        livro.codigo = 1003;
        livro.isbn = "978-85-325-2865-1";
        livro.quantidadePaginas = 310;
        livro.genero = "Fantasia";
        livro.disponivel = false;
        
        assertEquals("O Hobbit", livro.titulo);
        assertEquals("J.R.R. Tolkien", livro.autor);
        assertEquals(1937, livro.anoPublicacao);
        assertEquals(1003, livro.codigo);
        assertEquals("978-85-325-2865-1", livro.isbn);
        assertEquals(310, livro.quantidadePaginas);
        assertEquals("Fantasia", livro.genero);
        assertFalse(livro.disponivel);
    }
   
}
