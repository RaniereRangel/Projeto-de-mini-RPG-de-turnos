package labIRPGTest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import lab_I_RPG.Guerreiro;
import lab_I_RPG.Jogador;
import lab_I_RPG.Mago;

class JogadorTest {
	private Jogador j;
	
	@BeforeEach
	public void setUp() {
		j = new Jogador("Raul");
	}

    @Test
    public void testCriarJogador() {
       

        assertEquals("Raul", j.getNome());
        assertNotNull(j.getDado());
    }

    @Test
    public void testSetCombatenteGuerreiro() {
      
        j.setCombatente(1);

        assertNotNull(j.getCombatente());
        assertTrue(j.getCombatente() instanceof Guerreiro);
    }

    @Test
    public void testSetCombatenteMago() {
       

        j.setCombatente(2);

        assertNotNull(j.getCombatente());
        assertTrue(j.getCombatente() instanceof Mago);
    }

    @Test
    public void testjAtacar() {
      

        j.setCombatente(1);

        int dano = j.jogadorAtacar();

        assertEquals(j.getCombatente().getAtaque(),dano);
    }

    @Test
    public void testjDefender() {
        
        j.setCombatente(1);

        int vidaAntes = j.getCombatente().getVida();

        j.jogadorDefender();;

        j.receberDano(20);

        int vidaDepois = j.getCombatente().getVida();

        assertTrue(vidaDepois < vidaAntes);
    }

    @Test
    public void testReceberDano() {
       
        j.setCombatente(2);

        int vidaAntes = j.getCombatente().getVida();

        j.receberDano(20);

        int vidaDepois = j.getCombatente().getVida();

        assertTrue(vidaDepois < vidaAntes);
    }

    @Test
    public void testjRolarDado() {
       

        int valor = j.jogadorRolarDado();

        assertTrue(valor >= 1 && valor <= 6);
    }

    @Test
    public void testAtaqueAcertou() {
       

        j.jogadorRolarDado();

        boolean resultado = j.ataqueAcertou();

        assertNotNull(resultado);
    }
}