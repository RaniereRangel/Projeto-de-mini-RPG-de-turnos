package lab_I_RPG;


public class Jogador {
	private String nome;
	private Dado dado;
	private Combatente combatente;
	
	
	public Jogador(String nome) {
		this.nome = nome;
		this.dado = new Dado();
	}
	
	public void setCombatente(int classe) {
		this.combatente = atribuirClasse(classe);
	}
	
	public Combatente atribuirClasse(int classe) {
		if(classe == 1) {
			return new Guerreiro(nome);
		}else {
			return new Mago(nome);
		}
		
	}
	
	public int jogadorRolarDado() {
		dado.rolar();
		return dado.getValorAtual();
	}
	
	public boolean ataqueAcertou() {
		
		if(dado.getValorAtual() > 3) {
			return true;
		}else {
			return false;
		}
	}
	public int jogadorAtacar() {
		return getCombatente().atacar();
		
	
	}
	
	public void jogadorDefender() {
		getCombatente().seDefender();
	}
	
	public int receberDano(int dano) {
	    return getCombatente().sofrerAtaque(dano);
	}
	
	public String getNome() {
		return nome;
	}
	
	public Combatente getCombatente() {
		return combatente;
	}
	
	public Dado getDado() {
		return dado;
	}
	
	


}
