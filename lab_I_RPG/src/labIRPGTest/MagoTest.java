package labIRPGTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.*;


import lab_I_RPG.Mago;

public class MagoTest {
	private Mago m;
	
	@BeforeEach
	public void setUp() {
		m = new Mago("Presto");
	}
	
	@Test
	public void testarAtacar() {
		int atacar = m.atacar();
		
		assertEquals(14, atacar);
	}

}
