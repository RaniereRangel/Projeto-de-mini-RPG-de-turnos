package labIRPGTest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import lab_I_RPG.ControladorRPG;
import lab_I_RPG.Guerreiro;
import lab_I_RPG.Jogador;
import lab_I_RPG.Mago;

public class ControladorRPGTest {

    private ControladorRPG rpg;

    @BeforeEach
    public void setUp() {

        rpg = new ControladorRPG();

        rpg.atribuirJogador1("Arthur", 1);
        rpg.atribuirJogador2("Merlin", 2);
    }

    @Test
    public void testAtribuirJogador1() {

        assertNotNull(rpg.getJogador1());
        assertEquals("Arthur", rpg.getJogador1().getNome());

        assertTrue(rpg.getJogador1().getCombatente() instanceof Guerreiro);
    }

    @Test
    public void testAtribuirJogador2() {

        assertNotNull(rpg.getJogador2());
        assertEquals("Merlin", rpg.getJogador2().getNome());

        assertTrue( rpg.getJogador2().getCombatente() instanceof Mago);
    }

    @Test
    public void testDefinirQuemComeca() {

        rpg.definirQuemComeca();

        assertNotNull(rpg.getJogadorAtual());
        assertNotNull(rpg.getProximoJogador());

        assertNotEquals(rpg.getJogadorAtual(),rpg.getProximoJogador());
    }

    @Test
    public void testTrocarTurno() {

        rpg.definirQuemComeca();

        Jogador jogadorInicial = rpg.getJogadorAtual();

        rpg.trocarTurno();

        assertNotEquals(jogadorInicial, rpg.getJogadorAtual()
        );
    }

    @Test
    public void testChecarVencedorJogador1() {

        rpg.getJogador2().receberDano(999);

        String vencedor = rpg.checarVencedor();

        assertEquals("Arthur", vencedor);
    }

    @Test
    public void testChecarVencedorJogador2() {

        rpg.getJogador1().receberDano(999);

        String vencedor = rpg.checarVencedor();

        assertEquals("Merlin", vencedor);
    }
}