package lab_I_RPG;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		ControladorRPG RPG = new ControladorRPG();
		
		System.out.println("=== COMBATE RPG ===");
		
		System.out.println("Combatente 1");
		System.out.println("Nome: ");
		String nome1 = sc.nextLine();
		System.out.println("Classe [1] Guerreiro | [2] Mago : ");
		int classe = sc.nextInt();
		sc.nextLine();
		RPG.atribuirJogador1(nome1,classe);
		
		System.out.println("Combatente 2");
		System.out.println("Nome: ");
		String nome2 = sc.nextLine();
		System.out.println("Classe [1] Guerreiro | [2] Mago : ");
		int classe2 = sc.nextInt();
		sc.nextLine();
		RPG.atribuirJogador2(nome2, classe2);
		
		System.out.println("Sorteio inicial: ");
		RPG.definirQuemComeca();
		
		System.out.println(RPG.getJogador1().getNome() + " tirou "+ RPG.getJogador1().getDado().getValorAtual());
		System.out.println(RPG.getJogador2().getNome() + " tirou "+ RPG.getJogador2().getDado().getValorAtual());
		System.out.println(RPG.getJogadorAtual().getNome() + " começa!");
		
		while(RPG.getJogador1().getCombatente().checarVida() && RPG.getJogador2().getCombatente().checarVida()) {
			
			System.out.println("Turno de " + RPG.getJogadorAtual().getNome() +"| Vida: "+ RPG.getJogadorAtual().getCombatente().getVida());
			
			System.out.println("[1] Atacar | [2] Defender");
			int acao = sc.nextInt();
			sc.nextLine();
			if(acao == 1) {
				int dano;
				if(RPG.getJogadorAtual().ataqueAcertou()) {
					System.out.println("Ataque acertou!");
					dano = RPG.getJogadorAtual().jogadorAtacar();
				}else {
					System.out.println("Errou o ataque!");
					dano = 0;
				}
				int danoRecebido = RPG.getProximoJogador().receberDano(dano);
				System.out.println(RPG.getProximoJogador().getNome() + " recebeu " + danoRecebido + " de dano." );
	
			}else {
				System.out.println(RPG.getJogadorAtual().getNome() + " está se defendendo.");
				RPG.getJogadorAtual().jogadorDefender();
			}
			
			RPG.trocarTurno();	
		}
		System.out.println("Fim de combate!");
		System.out.println(RPG.checarVencedor() + " venceu!");
		
		sc.close();
	}


}
