# Projeto-de-mini-RPG-de-turnos
O projeto Mini RPG de Turnos é um sistema desenvolvido em Java que simula uma batalha entre dois jogadores em um combate por turnos. Cada jogador escolhe um personagem com uma classe específica, possuindo atributos próprios de ataque, defesa e vida.

No início da partida, os jogadores informam seus nomes e escolhem uma classe de combate, podendo ser Guerreiro ou Mago. Após a seleção, é realizado um sorteio utilizando um dado para definir qual jogador começará o combate.

Durante cada turno, o jogador pode executar ações como atacar ou defender. O ataque possui uma chance de acerto determinada pela rolagem de um dado. Caso o ataque seja bem-sucedido, o dano causado é calculado considerando os atributos do personagem e a defesa do adversário.

O sistema alterna automaticamente os turnos entre os jogadores até que a vida de um dos combatentes chegue a zero, encerrando a partida e declarando o vencedor.

O projeto utiliza conceitos fundamentais da Programação Orientada a Objetos (POO), como:

Encapsulamento → proteção dos atributos das classes;
Herança → criação de diferentes tipos de combatentes;
Polimorfismo → comportamento diferente para cada classe de personagem;
Composição → relação entre jogador, combatente e dado.

Além disso, o sistema foi estruturado para facilitar futuras melhorias, como adição de novas classes, habilidades especiais, sistema de itens e modos de batalha mais avançados.
