package biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para ItemBiblioteca usando JUnit.
 * 
 * @author Alexandre
 * @version 1.0
 */
public class ItemBibliotecaTest {
    
    private ItemBiblioteca item;
    private ItemBiblioteca item2;
    
    @BeforeEach
    public void setUp() {
        // Configuração executada antes de cada teste
        item = new ItemBiblioteca("Dom Casmurro", "Machado de Assis", 1899, 1001);
        item2 = new ItemBiblioteca();
    }
    
    // ========== TESTES DE CONSTRUTORES ==========
    
    @Test
    public void testConstrutorPadrao() {
        assertTrue(item2.disponivel);
    }
    
    @Test
    public void testConstrutorParametrizado() {
        assertEquals("Dom Casmurro", item.titulo);
        assertEquals("Machado de Assis", item.autor);
        assertEquals(1899, item.anoPublicacao);
        assertEquals(1001, item.codigo);
        assertTrue(item.disponivel);
    }
    
    // ========== TESTES DO MÉTODO EMPRESTAR() ==========
    
    @Test
    public void testEmprestarQuandoDisponivel() {
        String resultado = item.emprestar();
        assertEquals("Empréstimo realizado com sucesso!", resultado);
        assertFalse(item.disponivel);
    }
    
    @Test
    public void testEmprestarQuandoIndisponivel() {
        item.emprestar(); // Primeiro empresta para ficar indisponível
        String resultado = item.emprestar();
        assertEquals("NÃO é possível emprestar!", resultado);
        assertFalse(item.disponivel);
    }
    
    // ========== TESTES DO MÉTODO DEVOLVER() ==========
    
    @Test
    public void testDevolverQuandoIndisponivel() {
        item.emprestar(); // Primeiro empresta para ficar indisponível
        String resultado = item.devolver();
        assertEquals("Devolução realizada com sucesso!", resultado);
        assertTrue(item.disponivel);
    }
    
    @Test
    public void testDevolverQuandoDisponivel() {
        String resultado = item.devolver();
        assertEquals("NÃO é possível devolver!", resultado);
        assertTrue(item.disponivel);
    }
    
    // ========== TESTES DO MÉTODO EXIBIRDETALHES() ==========
    
    @Test
    public void testExibirDetalhesDisponivel() {
        String detalhes = item.exibirDetalhes();
        String esperado = "[1001] Título: Dom Casmurro - Autor: Machado de Assis - Ano: 1899 - Status: Disponível";
        assertEquals(esperado, detalhes);
    }
    
    @Test
    public void testExibirDetalhesEmprestado() {
        item.emprestar();
        String detalhes = item.exibirDetalhes();
        String esperado = "[1001] Título: Dom Casmurro - Autor: Machado de Assis - Ano: 1899 - Status: Emprestado";
        assertEquals(esperado, detalhes);
    }
    
    @Test
    public void testExibirDetalhesItem2() {
        item2.titulo = "A Hora da Estrela";
        item2.autor = "Clarice Lispector";
        item2.anoPublicacao = 1977;
        item2.codigo = 1002;
        
        String detalhes = item2.exibirDetalhes();
        String esperado = "[1002] Título: A Hora da Estrela - Autor: Clarice Lispector - Ano: 1977 - Status: Disponível";
        assertEquals(esperado, detalhes);
    }
    
    // ========== TESTES DO MÉTODO TOSTRING() ==========
    
    @Test
    public void testToString() {
        String str = item.toString();
        assertEquals("Codigo: 1001 - Título: Dom Casmurro", str);
    }
    
    @Test
    public void testToStringItem2() {
        item2.titulo = "A Hora da Estrela";
        item2.codigo = 1002;
        String str = item2.toString();
        assertEquals("Codigo: 1002 - Título: A Hora da Estrela", str);
    }
    
    // ========== TESTES DE ACESSO DIRETO A ATRIBUTOS ==========
    
    @Test
    public void testAcessoDiretoAtributos() {
        item.titulo = "O Alienista";
        item.autor = "Machado de Assis";
        item.anoPublicacao = 1882;
        item.codigo = 1003;
        item.disponivel = false;
        
        assertEquals("O Alienista", item.titulo);
        assertEquals("Machado de Assis", item.autor);
        assertEquals(1882, item.anoPublicacao);
        assertEquals(1003, item.codigo);
        assertFalse(item.disponivel);
    }

}