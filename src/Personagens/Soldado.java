package Personagens;

import Armas.Arma_IF;
import Jogo.InOut;

import Jogo.ArtManager;

public class Soldado extends Personagem {
    public Soldado(int velocidade, String nome, Arma_IF arma) {
        super(velocidade, nome, arma);
    }

    @Override
    public void desenhar() {
        String art = ArtManager.getAsciiArt("soldado");
        InOut.MsgDeInformacao(getNome(), "Desenhando Soldado Sprite... [Ver Terminal]");
        System.out.println(art);
    }
    
    @Override
    public void correr() {
        InOut.MsgDeInformacao(getNome(), "Correndo...");
    }
}
