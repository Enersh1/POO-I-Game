package Personagens;

import Armas.Arma_IF;
import Jogo.InOut;

public class lutSUMO extends Personagem {
    public lutSUMO(int velocidade, String nome, Arma_IF arma) {
        super(velocidade, nome, arma);
    }

    @Override
    public void desenhar() {
        InOut.MsgDeInformacao(getNome(), "Desenhando o Lutador de Sumô...");
    }
    
    @Override
    public void correr() {
        InOut.MsgDeInformacao(getNome(), "Correndo...");
    }
}
