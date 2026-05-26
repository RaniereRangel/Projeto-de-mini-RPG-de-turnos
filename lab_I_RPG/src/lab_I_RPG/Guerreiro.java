package lab_I_RPG;

public class Guerreiro extends Combatente {

	public Guerreiro(String nome) {
		super(nome, 40, 10, 4);
		
	}
	
	@Override
	public int atacar() {
		// TODO Auto-generated method stub
		return getAtaque();
	}

}
