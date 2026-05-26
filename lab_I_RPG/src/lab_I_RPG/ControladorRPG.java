package lab_I_RPG;


public class ControladorRPG {
	
	private Jogador jogador1;
	private Jogador jogador2;
	private Jogador jogadorAtual;
	private Jogador proximoJogador;
	
	public void atribuirJogador1(String nome,int classe) {
		jogador1 = new Jogador(nome);
		jogador1.setCombatente(classe);
	}
	public void atribuirJogador2(String nome,int classe) {
		jogador2 = new Jogador(nome);
		jogador2.setCombatente(classe);
	}
	
	public void definirQuemComeca() {

	    int dadoJogador1 = jogador1.jogadorRolarDado();
	    int dadoJogador2 = jogador2.jogadorRolarDado();

	    if(dadoJogador1 > dadoJogador2) {
	        jogadorAtual = jogador1;
	        proximoJogador = jogador2;
	    } else if(dadoJogador2 > dadoJogador1) {
	        jogadorAtual = jogador2;
	        proximoJogador = jogador1;
	    } else {
	        definirQuemComeca();
	    }

	}
	public void trocarTurno() {
	    Jogador auxiliar = jogadorAtual;
	    jogadorAtual = proximoJogador;
	    proximoJogador = auxiliar;
	}
	
	public String checarVencedor() {
		if(jogador1.getCombatente().checarVida()) {
			return jogador1.getNome();
		}else{
			return jogador2.getNome();
		}
	}
	public Jogador getJogador1() {
		return jogador1;
	}
	public Jogador getJogador2() {
		return jogador2;
	}
	public Jogador getJogadorAtual() {
		return jogadorAtual;
	}
	public Jogador getProximoJogador() {
		return proximoJogador;
	}

	
	

}
