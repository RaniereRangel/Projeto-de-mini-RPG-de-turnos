package labIRPGTest;

import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.*;

import lab_I_RPG.Dado;

public class DadoTest {
	private Dado d;
	
	@BeforeEach
	public void setUp() {
		d = new Dado();
	}
	
	@Test
	public void testarResultadoLógico() {
		d.rolar();
		int valor = d.getValorAtual();
		
		assertTrue(valor <= 6 && valor >= 1);
	}

}
