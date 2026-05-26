package labIRPGTest;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;

import lab_I_RPG.Combatente;

public class CombatenteTest {
	private Combatente c;
	
	@BeforeEach
	public void setUp() {
		c  = new Combatente("hugh", 40, 10, 5);
	}
	@Test
	public void testarAtacar() {
		int ataque = c.atacar();
		
		assertEquals(10,ataque);
	}
	@Test
	public void sofrerAtaqueSemDefesaAtivada(){
		int danoRecebido = c.sofrerAtaque(8);
		
		assertEquals(3, danoRecebido);
	}
	@Test
	public void sofrerAtaqueComDefesaAtivada(){
		
		c.seDefender();
		int danoRecebido = c.sofrerAtaque(10);
		
		assertEquals(0, danoRecebido);
	}
	@Test
	public void testarDefesaAtiva(){
		c.seDefender();
		int defesaAtiva = c.defesaAtivada(c.getDefesa());
		
		assertEquals(10, defesaAtiva);
	}
	@Test
	public void testarAtivarDefesa() {
		c.seDefender();
		boolean defesaAtivada = c.getDefesaSelecionada();
		
		assertTrue(defesaAtivada);
	}
	@Test
	public void testarZerarDanoSeDefesaForMaiorQueAtaque() {
		int danoZerado = c.zerarDano(-10);
		
		assertEquals(0, danoZerado);
	
	}
	@Test
	public void testarZerarVidaSeVidaFicarComValorNegativo() {
		c.sofrerAtaque(1000);
		int vida = c.getVida();

		assertEquals(0, vida);
	}
	
}
