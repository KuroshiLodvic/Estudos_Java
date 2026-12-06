package aula02.lab;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TemperaturaTest {

	@Test
	void testConverter1() {
		assertEquals(0.0f, Temperatura.converter(32), 0.1f);
	}

	@Test
	void testConverter2() {
		assertEquals(40.0f, Temperatura.converter(104), 0.1f);
	}
	
	@Test
	void testConverter3() {
		assertEquals(25.0f, Temperatura.converter(77), 0.1f);
	}
	
}
