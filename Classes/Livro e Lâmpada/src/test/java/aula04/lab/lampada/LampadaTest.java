package aula04.lab.lampada;

import Lab01.Lampada;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LampadaTest {

    private Lampada lampada;

    /**
     * Configuração executada antes de cada teste.
     * Cria uma lâmpada padrão para os testes.
     */
    @BeforeEach
    public void setUp() {
        lampada = new Lampada();
    }

    // ========== TESTES DE CONSTRUTORES ==========

    @Test
    public void testConstrutorPadrao() {
        assertEquals("LED", lampada.tipo);
        assertEquals("BRANCA", lampada.cor);
        assertFalse(lampada.estado);
        assertEquals("Desligada", lampada.getEstadoTexto());
    }

    @Test
    public void testConstrutorParametrizado() {
        Lampada lampada2 = new Lampada("FLUORESCENTE", "AMARELA");
        assertEquals("FLUORESCENTE", lampada2.tipo);
        assertEquals("AMARELA", lampada2.cor);
        assertFalse(lampada2.estado);
    }

    @Test
    public void testConstrutorParametrizadoComMaiusculas() {
        Lampada lampada2 = new Lampada("led", "branca");
        assertEquals("LED", lampada2.tipo);
        assertEquals("BRANCA", lampada2.cor);
    }

    // ========== TESTES DE MÉTODOS ==========

    @Test
    public void testLigar() {
        lampada.ligar();
        assertTrue(lampada.estado);
        assertEquals("Ligada", lampada.getEstadoTexto());
    }

    @Test
    public void testDesligar() {
        lampada.ligar(); // Liga primeiro
        lampada.desligar();
        assertFalse(lampada.estado);
        assertEquals("Desligada", lampada.getEstadoTexto());
    }

    @Test
    public void testAlternarEstado() {
        // Começa desligada
        assertFalse(lampada.estado);

        // Alterna para ligada
        lampada.alternarEstado();
        assertTrue(lampada.estado);

        // Alterna para desligada
        lampada.alternarEstado();
        assertFalse(lampada.estado);
    }

    // ========== TESTES DE GETTERS E SETTERS ==========

    @Test
    public void testTipo() {
        assertEquals("LED", lampada.tipo);
    }

    @Test
    public void testSetTipoValido() {
        lampada.tipo = "FLUORESCENTE";
        assertEquals("FLUORESCENTE", lampada.tipo);
    }

    @Test
    public void testCor() {
        assertEquals("BRANCA", lampada.cor);
    }

    @Test
    public void testSetCorValida() {
        lampada.cor = "AMARELA";
        assertEquals("AMARELA", lampada.cor);
    }


    // ========== TESTES DE MÉTODOS DE EXIBIÇÃO ==========

    @Test
    public void testGetEstadoTextoLigada() {
        lampada.ligar();
        assertEquals("Ligada", lampada.getEstadoTexto());
    }

    @Test
    public void testGetEstadoTextoDesligada() {
        assertEquals("Desligada", lampada.getEstadoTexto());
    }

    @Test
    public void testExibirInfo() {
        String info = lampada.exibirInfo();
        assertTrue(info.contains("LED"));
        assertTrue(info.contains("BRANCA"));
        assertTrue(info.contains("Desligada"));
    }

    @Test
    public void testExibirInfoAposMudancas() {
        lampada.tipo = "FLUORESCENTE";
        lampada.cor = "AMARELA";
        lampada.ligar();
        String info = lampada.exibirInfo();
        assertTrue(info.contains("FLUORESCENTE"));
        assertTrue(info.contains("AMARELA"));
        assertTrue(info.contains("Ligada"));
    }

    @Test
    public void testToString() {
        String str = lampada.toString();
        assertTrue(str.contains("LED"));
        assertTrue(str.contains("BRANCA"));
        assertTrue(str.contains("Desligada"));
    }

    // ========== TESTES DE CENÁRIOS ==========

    @Test
    public void testCenarioLigarDesligarMultiplasVezes() {
        for (int i = 0; i < 5; i++) {
            lampada.ligar();
            assertTrue(lampada.estado);
            lampada.desligar();
            assertFalse(lampada.estado);
        }
    }

    @Test
    public void testCenarioMudarTipoECor() {
        lampada.tipo = "FLUORESCENTE";
        lampada.cor = "RGB";
        assertEquals("FLUORESCENTE", lampada.tipo);
        assertEquals("RGB", lampada.cor);
    }

    @Test
    public void testCenarioLigarMudarCor() {
        lampada.ligar();
        assertTrue(lampada.estado);
        lampada.cor = "AMARELA";
        assertEquals("AMARELA", lampada.cor);
        assertTrue(lampada.estado); // Estado não muda
    }

    @Test
    public void testCenarioDesligarMudarTipo() {
        lampada.ligar();
        lampada.desligar();
        assertFalse(lampada.estado);
        lampada.tipo = "FLUORESCENTE";
        assertEquals("FLUORESCENTE", lampada.tipo);
        assertFalse(lampada.estado); // Estado não muda
    }
}