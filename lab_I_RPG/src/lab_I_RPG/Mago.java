package lab_I_RPG;

public class Mago extends Combatente {

	public Mago(String nome) {
		super(nome, 30, 14, 2);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public int atacar() {
		// TODO Auto-generated method stub
		return getAtaque();
	}
	


}
