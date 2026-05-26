package lab_I_RPG;
import java.util.Random;

public class Dado {
    private int faces;
    private int valorAtual;
    private Random gerador;

    // Construtor padrão (dado de 6 faces)
    public Dado() {
        this.faces = 6;
        this.gerador = new Random();
    }


    // Método para simular a rolagem
    public int rolar() {
        this.valorAtual = gerador.nextInt(this.faces) + 1;
        return this.valorAtual;
    }

    // Getter para obter o valor atual
    public int getValorAtual() {
        return valorAtual;
    }
}