package Personagens;

import Armas.Arma_IF;
import Jogo.ArtManager;
import Jogo.InOut;
import excecoes.AcaoInvalidaException;

public class DragaoAlado extends Personagem {
    public DragaoAlado(int velocidade, String nome, Arma_IF arma) {
        super(velocidade, nome, arma); // oq super faz mesmo?
    }

    @Override
    public void desenhar(){
        InOut.MsgDeInformacao(getNome(), "Desenhando Dragão Alado de Olhos Azuis... [Ver Terminal]");
        String art = ArtManager.getAsciiArt("dragao");
        System.out.println("\n\n\n");
        System.out.println(art);
    }

    @Override
    public void voar(){
        InOut.MsgDeInformacao(getNome(), "Voando...");
    }

    @Override
    public void correr() throws AcaoInvalidaException {
        throw new AcaoInvalidaException(getNome() + " é um Dragão Alado, não pode correr!");
    }
}
