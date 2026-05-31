package Personagens;

import Armas.Arma_IF;
import Jogo.InOut;
import excecoes.AcaoInvalidaException;

public class General extends Personagem {
    public General(int velocidade, String nome, Arma_IF arma) {
        super(velocidade, nome, arma);
    }

    @Override
    public void desenhar() {
        InOut.MsgDeInformacao(getNome(), "Desenhando o General...");
    }
    
    @Override
    public void correr() {
        InOut.MsgDeInformacao(getNome(), "Correndo...");
    }
}