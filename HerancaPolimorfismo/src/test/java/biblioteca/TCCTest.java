package biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para TCC usando JUnit.
 *
 * @author Alexandre
 * @version 1.0
 */
public class TCCTest {

    private TCC tcc;
    private TCC tcc2;

    @BeforeEach
    public void setUp() {
        tcc = new TCC(
            "Sistema de Recomendação para Bibliotecas",
            "Maria Santos",
            2024,
            2001,
            "Ciência da Computação",
            "Prof. Dr. Carlos Silva",
            "Inteligência Artificial"
        );

        tcc2 = new TCC();
    }

    // ========== TESTES DE CONSTRUTORES ==========

    @Test
    public void testConstrutorPadrao() {
        assertTrue(tcc2.disponivel);
    }

    @Test
    public void testConstrutorParametrizado() {
        assertEquals("Sistema de Recomendação para Bibliotecas", tcc.titulo);
        assertEquals("Maria Santos", tcc.autor);
        assertEquals(2024, tcc.anoPublicacao);
        assertEquals(2001, tcc.codigo);
        assertEquals("Ciência da Computação", tcc.curso);
        assertEquals("Prof. Dr. Carlos Silva", tcc.orientador);
        assertEquals("Inteligência Artificial", tcc.area);
        assertTrue(tcc.disponivel);
    }

    // ========== TESTES DE HERANÇA ==========
    @Test
    public void testHerancaItemBiblioteca() {
        assertTrue(tcc instanceof ItemBiblioteca);
    }

    // ========== TESTES DO MÉTODO EMPRESTAR() - SOBRESCRITO ==========
    @Test
    public void testEmprestarQuandoDisponivel() {
        String resultado = tcc.emprestar();
        assertEquals("Trabalho de Conclusão de Curso Sistema de Recomendação para Bibliotecas emprestado. Prazo de devolução: 15 dias", resultado);
        assertFalse(tcc.disponivel);
    }

    @Test
    public void testEmprestarQuandoIndisponivel() {
        tcc.emprestar(); // Primeiro empresta
        String resultado = tcc.emprestar();
        assertEquals("Trabalho de Conclusão de Curso Sistema de Recomendação para Bibliotecas NÃO está disponível para empréstimo.", resultado);
        assertFalse(tcc.disponivel);
    }

    // ========== TESTES DO MÉTODO DEVOLVER() - SOBRESCRITO ==========

    @Test
    public void testDevolverQuandoIndisponivel() {
        tcc.emprestar(); // Primeiro empresta
        String resultado = tcc.devolver();
        assertEquals("Trabalho de Conclusão de Curso Sistema de Recomendação para Bibliotecas pode ser devolvido", resultado);
        assertTrue(tcc.disponivel);
    }

    @Test
    public void testDevolverQuandoDisponivel() {
        String resultado = tcc.devolver();
        assertEquals("Trabalho de Conclusão de Curso Sistema de Recomendação para Bibliotecas NÃO pode ser devolvido", resultado);
        assertTrue(tcc.disponivel);
    }

    // ========== TESTES DO MÉTODO EXIBIRDETALHES() - SOBRESCRITO ==========
    @Test
    public void testExibirDetalhesDisponivel() {
        String detalhes = tcc.exibirDetalhes();
        String esperado = "[2001] TCC Título: Sistema de Recomendação para Bibliotecas - Autor: Maria Santos - Orientador: Prof. Dr. Carlos Silva - Curso: Ciência da Computação - Ano: 2024 - Área: Inteligência Artificial - Status: Disponível";
        assertEquals(esperado, detalhes);
    }

    @Test
    public void testExibirDetalhesEmprestado() {
        tcc.emprestar();
        String detalhes = tcc.exibirDetalhes();
        String esperado = "[2001] TCC Título: Sistema de Recomendação para Bibliotecas - Autor: Maria Santos - Orientador: Prof. Dr. Carlos Silva - Curso: Ciência da Computação - Ano: 2024 - Área: Inteligência Artificial - Status: Emprestado";
        assertEquals(esperado, detalhes);
    }

    // ========== TESTES DO MÉTODO TOSTRING() - SOBRESCRITO ==========
    @Test
    public void testToString() {
        String str = tcc.toString();
        assertEquals("[2001] TCC Sistema de Recomendação para Bibliotecas de Maria Santos, orientado por Prof. Dr. Carlos Silva", str);
    }

    @Test
    public void testToStringTCC2() {
        tcc2.titulo = "Aplicativo de Controle Financeiro";
        tcc2.autor = "João Pereira";
        tcc2.codigo = 2002;
        tcc2.orientador = "Profa. Ana Souza";
        String str = tcc2.toString();
        assertEquals("[2002] TCC Aplicativo de Controle Financeiro de João Pereira, orientado por Profa. Ana Souza", str);
    }

    // ========== TESTES DE ACESSO DIRETO A ATRIBUTOS ==========

    @Test
    public void testAcessoDiretoAtributos() {
        tcc.titulo = "Sistema de Automação Residencial";
        tcc.autor = "João Silva";
        tcc.anoPublicacao = 2025;
        tcc.codigo = 2003;
        tcc.curso = "Engenharia de Software";
        tcc.orientador = "Prof. Dr. Pedro Santos";
        tcc.area = "IoT";
        tcc.disponivel = false;

        assertEquals("Sistema de Automação Residencial", tcc.titulo);
        assertEquals("João Silva", tcc.autor);
        assertEquals(2025, tcc.anoPublicacao);
        assertEquals(2003, tcc.codigo);
        assertEquals("Engenharia de Software", tcc.curso);
        assertEquals("Prof. Dr. Pedro Santos", tcc.orientador);
        assertEquals("IoT", tcc.area);
        assertFalse(tcc.disponivel);
    }

}
