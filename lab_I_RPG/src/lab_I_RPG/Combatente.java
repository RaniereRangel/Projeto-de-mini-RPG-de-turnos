package lab_I_RPG;

public class Combatente {
	
	private String nome;
	private int ataque;
	private int defesa;
	private int vida;
	private boolean defesaSelecionada;
	
	public Combatente(String nome,  int vida, int ataque, int defesa) {
		this.nome = nome;
		this.ataque = ataque;
		this.defesa = defesa;
		this.vida = vida;
		this.defesaSelecionada = false;
	}
	
	public int atacar() {
		return getAtaque();
	};
	
	public int sofrerAtaque(int ataqueSofrido) {
		int defesaAtual = defesa;
		
		defesaAtual = defesaAtivada(defesaAtual);
		int danoRecebido = ataqueSofrido - defesaAtual;
		danoRecebido = zerarDano(danoRecebido);
		
		vida -= danoRecebido;
		
		zerarVida();
		
		return danoRecebido;
	}

	public void zerarVida() {
		if(vida < 0) {
			vida = 0;
		}
	}

	public int zerarDano(int danoRecebido) {
		if(danoRecebido < 0) {
			danoRecebido = 0;
		}
		return danoRecebido;
	}

	public int defesaAtivada(int defesaAtual) {
		if(defesaSelecionada) {
			defesaAtual = defesaAtual*2;
			defesaSelecionada = false;
		}
		return defesaAtual;
	}
	
	public void seDefender() {
		defesaSelecionada = true;
	}
	public boolean checarVida() {
		if(vida > 0) {
			return true;
		}else {
			return false;
		}
	}
	public int getVida() {
		return vida;
	}
	
	public int getAtaque() {
		return ataque;
	}
	
	public int getDefesa() {
		return defesa;
	}
	public String getNome() {
		return nome;
	}
	
	public boolean getDefesaSelecionada() {
		return defesaSelecionada;
	}
	
	
	
	
	
	

}
