package lab06;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import lab06.exception.CampoVazioException;
import lab06.exception.NotaInvalidaException;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DiscenteTest {

	private Discente discente;

	@BeforeEach
	public void setUp() throws CampoVazioException {
		discente = new Discente("Alberto", "12345");
	}

	@Test
	void testNotaInvalidaException() {
		NotaInvalidaException nie = new NotaInvalidaException();
		assertEquals("A nota é inválida!", nie.getMessage());
	}

	@Test
	void testCampoVazioException() {
		CampoVazioException cve = new CampoVazioException();
		assertEquals("Nenhum valor foi fornecido, campo vazio!", cve.getMessage());
	}

	@Test
	void testConstrutor() {
		assertEquals("Alberto", discente.getNome());
		assertEquals("12345", discente.getMatricula());
	}

	@Test
	void testNomeVazioConstrutor() {
		try {
			discente = new Discente("", "");
			fail();
		} catch (CampoVazioException e) {
			assertEquals("Nenhum valor foi fornecido, campo vazio!", e.getMessage());
			// pass
		}
	}

	@Test
	void testNomeVazioSetNome() {
		try {
			discente.setNome("");
			fail();
		} catch (CampoVazioException e) {
			assertEquals("Nenhum valor foi fornecido, campo vazio!", e.getMessage());
			// pass
		}
	}

	@Test
	void testMatriculaVaziaConstrutor() {
		try {
			discente = new Discente("Alberto", "");
			fail();
		} catch (CampoVazioException e) {
			assertEquals("Nenhum valor foi fornecido, campo vazio!", e.getMessage());
			// pass
		}
	}

	@Test
	void testMatriculaVaziaSetMatricula() {
		try {
			discente.setMatricula("");
			fail();
		} catch (CampoVazioException e) {
			assertEquals("Nenhum valor foi fornecido, campo vazio!", e.getMessage());
			// pass
		}
	}

	@Test
	void testSetNotasValidas() {
		try {
			assertEquals(0.0f, discente.getNota1());
			discente.setNota1(8.0f);
			assertEquals(8.0f, discente.getNota1());

			assertEquals(0.0f, discente.getNota2());
			discente.setNota2(9.0f);
			assertEquals(9.0f, discente.getNota2());
		} catch (NotaInvalidaException e) {
			fail();
		}
	}

	@Test
	void testSetNota1Invalida() {
		try {
			assertEquals(0.0f, discente.getNota1());
			discente.setNota1(-5.0f);
			fail();
		} catch (NotaInvalidaException e) {
			assertEquals("A nota é inválida!", e.getMessage());
			// pass
		}
	}

	@Test
	void testSetNota2Invalida() {
		try {
			assertEquals(0.0f, discente.getNota2());
			discente.setNota2(-5.0f);
			fail();
		} catch (NotaInvalidaException e) {
			assertEquals("A nota é inválida!", e.getMessage());
			// pass
		}
	}

}
