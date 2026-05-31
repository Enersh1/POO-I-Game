package Personagens;

import Armas.Arma_IF;
import Jogo.InOut;

public class Mago extends Personagem {
    public Mago(int velocidade, String nome, Arma_IF arma) {
        super(velocidade, nome, arma);
    }

    @Override
    public void desenhar() {
        InOut.MsgDeInformacao(getNome(), "Desenhando o Mago...");
    }
    
    @Override
    public void correr() {
        InOut.MsgDeInformacao(getNome(), "Correndo...");
    }

}