package labIRPGTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.*;


import lab_I_RPG.Guerreiro;

public class GuerreiroTest {
	private Guerreiro g;
	
	@BeforeEach
	public void setUp() {
		g = new Guerreiro("Eric");
	}
	
	@Test
	public void testarAtacar() {
		int atacar = g.atacar();
		
		assertEquals(10, atacar);
	}

}
